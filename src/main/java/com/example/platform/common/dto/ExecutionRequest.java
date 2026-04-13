package com.example.platform.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;

public record ExecutionRequest(@NotNull UUID submissionId,
                               @NotNull UUID userId,
                               @NotNull Language language,
                               @NotBlank @Size(max = 20000) String sourceCode,
                               @Size(max = 8000) String stdin,
                               Instant submittedAt) {
}
