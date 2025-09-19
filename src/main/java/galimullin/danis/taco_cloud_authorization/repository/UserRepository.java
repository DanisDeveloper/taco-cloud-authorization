package galimullin.danis.taco_cloud_authorization.repository;

import galimullin.danis.taco_cloud_authorization.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
