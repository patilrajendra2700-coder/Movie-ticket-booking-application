package service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import domain.Movie;
import domain.Review;
import exception.NotFoundException;
import jakarta.persistence.EntityNotFoundException;
import repository.MovieRepository;
import repository.ReviewRepository;
import resource.ReviewResource;

@Service
public class ReviewService {
       
	@Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private MovieRepository movieRepository;

    public void addReview(Review review) {
        Movie movie=movieRepository.findById(review.getMovie().getId()).orElse(null);
        reviewRepository.save(review);
        //need to optimized
        //exception handling.
        if(movie!=null) {
            Double average = reviewRepository.getReviewAverage(movie.getId());
            movie.setRating(average);
            movieRepository.save(movie);
        }

    }

    public ReviewResource getReviewById(Long reviewId) {

        Optional<Review> review= reviewRepository.findById(reviewId);
        if(review.isEmpty()) {
            throw new EntityNotFoundException("Review Not Found with ID: " + reviewId);
        }
        return review.map(Review::toResource).orElse(null);

    }
}
