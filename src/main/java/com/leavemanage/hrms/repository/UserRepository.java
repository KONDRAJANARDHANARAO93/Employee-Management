package com.leavemanage.hrms.repository;

import com.leavemanage.hrms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {
  Optional<User> findByEmail(String Email);
    boolean existsByEmail(String email);
}
