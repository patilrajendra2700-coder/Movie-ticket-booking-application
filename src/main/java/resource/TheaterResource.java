package resource;

import java.util.List;
import java.util.Set;

import enums.SeatType;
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
public class TheaterResource {
          
	    private long id;
	    
	    private String name;
	    
	    private String city;
	    
	    private String address;
	    
	    private List<ShowResource> shows;
}
