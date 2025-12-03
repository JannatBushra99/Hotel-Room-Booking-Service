package bd.edu.seu.hotelsummer.repository;

import bd.edu.seu.hotelsummer.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
