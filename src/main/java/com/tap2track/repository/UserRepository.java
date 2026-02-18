package com.tap2track.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tap2track.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
