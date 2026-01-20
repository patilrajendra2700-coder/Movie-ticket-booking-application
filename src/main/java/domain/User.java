package domain;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import enums.Role;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import resource.UserResource;

@Entity
@Table(name="users")
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class User implements UserDetails {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(name="name",nullable=false)
	private String name;
	
	@Column(name="password",nullable=false)
	private String password;
	
	@Column(name="mobile",nullable=false)
	private String mobile;
	
	@Column(name="email",nullable=false)
	private String email;
	
	  @OneToMany(mappedBy="user",cascade=CascadeType.ALL)
	  private List<Ticket> ticketEntities;
	  
	  @Enumerated(EnumType.STRING)
	  @Column(name="role",columnDefinition="varchar(30) default 'USER'")
      private Role role;
	  
	  public static User toEntity(UserResource userResource) {
		   return User.builder().name(userResource.getName()).password(userResource.getPassword())
				   .role(userResource.getRole()).mobile(userResource.getMobile())
				   .email(userResource.getEmail()).build();
	  }
	  
	  public static UserResource toResource(User user) {
		   return UserResource.builder().id(user.getId()).name(user.getName()).password(user.getPassword())
				   .role(user.getRole()).mobile(user.getMobile()).email(user.getEmail())
				   .tickets(Ticket.toResource(user.getTicketEntities())).build();
	  }
	  
	  @Override
	  public Collection<? extends GrantedAuthority> getAuthorities(){
		   return Arrays.stream(this.role.toString().split(",")).map(SimpleGrantedAuthority::new).collect(Collectors.toList());
	  }
	  
	  @Override
	  public String getUsername() {
		   return name;
	  }
	  
	  @Override
	  public boolean isAccountNonExpired() {
		  return true;
	  }
	  
	  @Override
	  public boolean isAccountNonLocked() {
		  return true;
	  }
	  
	  @Override
	  public boolean isCredentialsNonExpired() {
		  return true;
	  }
	  
	  @Override
	  public boolean isEnabled() {
		  return true;
	  }
}
