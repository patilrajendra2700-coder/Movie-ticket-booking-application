package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import domain.Theater;

@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long>{

}
