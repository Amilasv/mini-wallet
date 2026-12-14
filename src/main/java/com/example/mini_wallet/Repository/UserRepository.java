package com.example.mini_wallet.Repository;
import com.example.mini_wallet.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Email-ə görə istifadəçini tapır (login, pul alanı tapmaq)
    Optional<User> findByEmail(String email);

    // Bu email artıq qeydiyyatdadırmı? (register)
    boolean existsByEmail(String email);
}