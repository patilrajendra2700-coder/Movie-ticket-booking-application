package domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;

import enums.Genre;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import resource.ShowResource;
import resource.TicketResource;

@Entity
@EntityListeners(value= {AuditingEntityListener.class})
@Table(name="tickets")
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class Ticket {
          
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(name="allotted_seats",nullable=false)
	private String allottedSeats;
	
	@Column(name="amount",nullable=false)
	private double amount;
	
	@CreationTimestamp
	@Column(name="booked_at",nullable=false)
	private LocalDateTime bookedAt;
	
	  @ManyToOne
	  @JsonIgnore
	  private User user;
	  
	  @ManyToOne
	  @JsonIgnore
	  private Show show;
	  
	  @OneToMany(mappedBy="ticket",cascade=CascadeType.ALL)
	  @JsonIgnore
	  private List<ShowSeat> seats;
	  
	  public static List<TicketResource> toResource(List<Ticket> tickets){
		    if(!CollectionUtils.isEmpty(tickets)) {
		    	return tickets.stream().map(Ticket::toResource).collect(Collectors.toList());
		    }
		    return new ArrayList<>();
	  }
	  
	  public static Ticket toEntity(TicketResource ticketResource) {
		   return Ticket.builder().allottedSeats(ticketResource.getAllottedSeats()).amount(ticketResource.getAmount()).build();
	  }
	  
	  
	  public static TicketResource toResource(Ticket ticketEntity) {
		   ShowResource showResource = null;
		   if(ticketEntity.getShow() != null) {
			   showResource = ShowResource.builder()
					   .id(ticketEntity.getShow().getId())
					   .showTime(ticketEntity.getShow().getShowTime())
					   .movieId(ticketEntity.getShow().getMovie().getId())
					   .theaterId(ticketEntity.getShow().getTheater().getId())
					   .build();
		   }
		   return TicketResource.builder()
				   .id(ticketEntity.getId())
				   .allottedSeats(ticketEntity.getAllottedSeats())
				   .amount(ticketEntity.getAmount())
				   .bookedAt(ticketEntity.getBookedAt())
				   .show(showResource)
				   .build();
	  }
}
