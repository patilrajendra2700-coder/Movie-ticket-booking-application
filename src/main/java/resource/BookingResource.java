package resource;

import java.util.Set;

import enums.SeatType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
public class BookingResource {
	
	  @NotEmpty(message="SeatNumbers cannot be empty")
      private Set<String> seatsNumbers;
      
	  @Min(value=1,message="Invalid user ID")
      private long userId;
      
	  @Min(value=1,message="Invalid show ID")
      private long showId;
      
	  @NotNull(message="seatType cannot be null")
      private SeatType seatType;
}
