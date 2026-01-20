package domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;

import enums.Genre;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import resource.MovieResource;
import resource.ReviewResource;


@Entity
@Table(name="review_table")
@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
@ToString
public class Review {
    
	@Id
	@Column(name="id",nullable=false)
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;
	
	private String movieReview;
	
	private double rating;
	
	@ManyToOne
	@JoinColumn(name="movie_id",nullable=false)
	@JsonIgnore
	private Movie movie; //it will add foregion key in mysql table with <TABLE_NAME>_<ID_NAME> -->//movie_movie_id
	
	@CreationTimestamp
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	private LocalDateTime updatedDate;
	
	public static Review toEntity(ReviewResource reviewResource) {
		  return Review.builder().movieReview(reviewResource.getMovieReview()).rating(reviewResource.getRating()).movie(Movie.builder().id(reviewResource.getMovieId()).build()).build();
	}
	
	public static ReviewResource toResource(Review review) {
		  return ReviewResource.builder().movieReview(review.getMovieReview()).rating(review.getRating()).movieId(review.getMovie().getId()).build();
	}
	
	public static List<ReviewResource> toResource(List<Review> reviews){
		  if(CollectionUtils.isEmpty(reviews)) {
			  return new ArrayList<>();
		  }
		  else {
			  return reviews.stream().map(Review::toResource).collect(Collectors.toList());
		  }
	}

	
}
