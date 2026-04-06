package com.orderManagement.system.repo;

import com.orderManagement.system.entity.userPassword;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface userDetailsRepo extends JpaRepository<userPassword,Long> {
    Optional<userPassword> findByUsername(String username);

}
