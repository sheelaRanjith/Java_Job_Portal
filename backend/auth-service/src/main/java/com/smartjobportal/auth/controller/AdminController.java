package com.smartjobportal.auth.controller;

import com.smartjobportal.auth.entity.User;
import com.smartjobportal.auth.service.AuthService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final AuthService authService;

    public AdminController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/users")
    public List<User> users() { return authService.getUsers(); }

    @GetMapping("/employers/pending")
    public List<User> pendingEmployers() { return authService.pendingEmployers(); }

    @PatchMapping("/employers/{id}/approval")
    public User approval(@PathVariable Long id, @RequestParam boolean approved) {
        return authService.setApproval(id, approved);
    }
}
