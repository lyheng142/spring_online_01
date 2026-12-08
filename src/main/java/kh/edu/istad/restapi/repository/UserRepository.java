package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Refer data access object implementation
public interface UserRepository extends JpaRepository<User, UUID> {
//     return true if user exit if not it will false

    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);

    Optional<User> findByFullName(String fullName);

    List<User> findByUsernameAndPassword(String username, String password);


}