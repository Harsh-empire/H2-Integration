package com.h2integration.midascore.repository;

import com.h2integration.midascore.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
