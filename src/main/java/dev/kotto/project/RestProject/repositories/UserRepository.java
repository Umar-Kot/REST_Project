package dev.kotto.project.RestProject.repositories;

import dev.kotto.project.RestProject.dto.UserDTO;
import dev.kotto.project.RestProject.model.User;
import dev.kotto.project.RestProject.model.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findAllByStatus(UserStatus status);

    List<UserDTO> findAllByEmail(String email);
}
