package kg.megalab.basic_auth.repositories;

import kg.megalab.basic_auth.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends JpaRepository<Users, Long> {

    Users findByLogin(String login);
}
