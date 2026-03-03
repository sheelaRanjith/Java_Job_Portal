package com.smartjobportal.auth.dto;

import com.smartjobportal.auth.entity.Role;
import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank String fullName,
        @Email @NotBlank String email,
        @Size(min = 8) String password,
        @NotNull Role role
) {}
