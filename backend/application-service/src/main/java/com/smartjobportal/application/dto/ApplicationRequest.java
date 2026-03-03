package com.smartjobportal.application.dto;

import jakarta.validation.constraints.NotNull;

public record ApplicationRequest(@NotNull Long jobId, @NotNull Long candidateId) {}
