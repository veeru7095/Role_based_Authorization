package com.apk.example.rolebasedauthorization.Repository;

import com.apk.example.rolebasedauthorization.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity , Long> {
    Optional<UserEntity> findByEmail(String username);
}
