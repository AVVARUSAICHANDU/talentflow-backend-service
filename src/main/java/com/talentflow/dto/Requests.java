package com.talentflow.dto;

import jakarta.validation.constraints.*;
import java.time.Instant;

public final class Requests {
    public record CreateDepartmentRequest(
        @NotBlank String name,
        @NotBlank String costCenter
    ) {}

    public record CreateUserRequest(
        @NotBlank String fullName,
        @NotBlank @Email String email,
        @NotBlank String role,
        @NotNull Long departmentId
    ) {}

    public record UpdateUserRoleRequest(@NotBlank String role) {}

    public record CreateJobRequest(
        @NotBlank String title,
        @NotBlank String location,
        @NotBlank String description,
        @NotNull Long departmentId,
        @NotNull Long hiringManagerId
    ) {}

    public record UpdateJobRequest(
        @NotBlank String title,
        @NotBlank String location,
        @NotBlank String description
    ) {}

    public record UpdateStatusRequest(@NotBlank String status) {}

    public record CandidateRequest(
        @NotBlank String fullName,
        @NotBlank @Email String email,
        String phone,
        String resumeUrl,
        @Min(0) Integer yearsExperience
    ) {}

    public record CreateApplicationRequest(
        @NotNull Long jobId,
        @NotNull Long candidateId,
        String notes
    ) {}

    public record CreateInterviewRequest(
        @NotNull Long applicationId,
        @NotNull Long interviewerId,
        @NotNull Instant scheduledAt,
        @NotBlank String roundName
    ) {}

    public record UpdateInterviewOutcomeRequest(
        @NotBlank String outcome,
        String feedback
    ) {}
}
