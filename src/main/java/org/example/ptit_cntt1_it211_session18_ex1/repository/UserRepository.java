package org.example.ptit_cntt1_it211_session18_ex1.repository;

import org.example.ptit_cntt1_it211_session18_ex1.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
