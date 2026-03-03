package com.smartjobportal.auth.dto;

public record AuthResponse(String token, String role, String email, boolean approved) {}
