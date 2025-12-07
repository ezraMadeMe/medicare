package com.medicare.companion.domain.repository;

import com.medicare.companion.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    // JPA가 알아서 'SELECT * FROM users' 기능을 만들어줍니다.
}