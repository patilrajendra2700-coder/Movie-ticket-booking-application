package domain;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import enums.Genre;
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
import resource.MovieResource;

@Entity
@Table(name="movies")
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class Movie {
    
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable=false)
	private String title;
	
	@Enumerated(EnumType.STRING)
	private Genre genre;
	
	private Double rating;
	
	@OneToMany(mappedBy="movie")
	private List<Review> reviews;
	
	@OneToMany(mappedBy="movie", cascade=CascadeType.ALL)
	@JsonIgnore
	@Builder.Default
	private List<Show> shows=new ArrayList<>();
	
	public static Movie toEntity(MovieResource movieRequest) {
		  return Movie.builder().title(movieRequest.getTitle()).genre(movieRequest.getGenre()).build();
	}
	
	public static MovieResource toResource(Movie movie) {
		  return MovieResource.builder().id(movie.getId()).title(movie.getTitle()).genre(movie.getGenre()).reviews(Review.toResource(movie.getReviews())).build();
	}
	
}
