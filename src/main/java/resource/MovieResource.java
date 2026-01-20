package resource;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


import domain.Movie;
import domain.Review;
import domain.Show;
import enums.Genre;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class MovieResource {
	
           private long id;
           
           private String title;
           
           private Genre genre;
           
           private List<ReviewResource> reviews;
           
}
