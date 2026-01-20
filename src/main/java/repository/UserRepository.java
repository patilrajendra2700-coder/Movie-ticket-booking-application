package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
           
	boolean existsByMobile(String mobile);

	User findByName(String name);
}
