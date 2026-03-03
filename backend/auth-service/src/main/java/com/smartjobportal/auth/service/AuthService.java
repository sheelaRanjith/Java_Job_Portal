package com.smartjobportal.auth.service;

import com.smartjobportal.auth.dto.*;
import com.smartjobportal.auth.entity.Role;
import com.smartjobportal.auth.entity.User;
import com.smartjobportal.auth.exception.ResourceNotFoundException;
import com.smartjobportal.auth.repository.UserRepository;
import com.smartjobportal.auth.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final EmailService emailService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.emailService = emailService;
    }

    public AuthResponse register(RegisterRequest request) {
        boolean approved = request.role() == Role.CANDIDATE;
        User user = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .approved(approved)
                .build();
        userRepository.save(user);
        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(token, user.getRole().name(), user.getEmail(), user.isApproved());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(token, user.getRole().name(), user.getEmail(), user.isApproved());
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public List<User> pendingEmployers() {
        return userRepository.findByRoleAndApproved(Role.EMPLOYER, false);
    }

    public User setApproval(Long id, boolean approved) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setApproved(approved);
        userRepository.save(user);
        emailService.sendApprovalMail(user.getEmail(), approved ? "Your employer account has been approved." : "Your employer account has been rejected.");
        return user;
    }
}
