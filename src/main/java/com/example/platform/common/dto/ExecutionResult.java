package com.example.platform.common.dto;

import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record ExecutionResult(@NotNull UUID submissionId,
                              @NotNull SubmissionStatus status,
                              String stdout,
                              String stderr,
                              int exitCode,
                              long runtimeMillis,
                              long memoryBytes,
                              Instant completedAt) {
}
