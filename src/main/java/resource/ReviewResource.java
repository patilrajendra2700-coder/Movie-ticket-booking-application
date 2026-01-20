package resource;

import java.util.List;

import enums.Genre;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ReviewResource {
        
	private String movieReview;
	
	private double rating;
	
	private Long movieId;
}
