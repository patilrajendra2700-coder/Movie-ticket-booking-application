package resource;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


import domain.Movie;
import domain.Review;
import domain.Show;
import domain.ShowSeat;
import enums.Genre;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TicketMessage {
        
	private String userName;
	
	private String mobile;
	
	private String email;
	
	private Show show;
	
	private List<ShowSeat> seats;
}
