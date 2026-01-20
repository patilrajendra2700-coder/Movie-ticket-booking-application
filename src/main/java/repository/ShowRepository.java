package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import domain.Show;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long>{
      
	    @Query(value = "select s.* from shows s, movies m , theaters t where m.id=s.movie_id and s.theater_id=t.id and LOWER(m.title)=LOWER(?) and LOWER(t.city)=LOWER(?)",nativeQuery = true)
	    List<Show> findByMovieNameAndCity(String movieName,String city);

	    @Query(value= "select s.* from shows s, theaters t where s.theater_id=t.id and LOWER(t.city)=LOWER(?)",nativeQuery = true)
	    List<Show> findByCity(String city);

	    @Query(value =" select s.* from shows s, theaters t where s.theater_id=t.id and LOWER(t.name)=LOWER(?) and LOWER(t.city)=LOWER(?)",nativeQuery = true)
	    List<Show> findByTheaterAndCity(String theaterName, String cityName);
}
