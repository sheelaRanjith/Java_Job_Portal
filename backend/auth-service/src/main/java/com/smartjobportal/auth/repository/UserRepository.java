package com.smartjobportal.auth.repository;

import com.smartjobportal.auth.entity.Role;
import com.smartjobportal.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByRoleAndApproved(Role role, boolean approved);
}
