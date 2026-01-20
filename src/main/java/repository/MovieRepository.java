package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import domain.Movie;
import enums.Genre;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long>{
	
	boolean existsByTitle(String title);

	public Movie findByTitle(String title);

	public List<Movie> findByGenre(Genre genre);
}
