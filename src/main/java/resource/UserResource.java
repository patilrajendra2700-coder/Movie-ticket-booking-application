package resource;

import java.util.List;
import java.util.Set;

import enums.Role;
import enums.SeatType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class UserResource {
        private long id;
        
        @NotBlank(message="User name is Mandatory")
        private String name;
        
        @NotBlank(message="password is Mandatory")
        private String password;
        
        private Role role;
        
        @NotBlank(message="Mobile is Mandatory")
        private String mobile;
        
        @NotBlank(message="Email is Mandatory")
        private String email;
        
        private List<TicketResource> tickets;
}
