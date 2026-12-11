package com.service.organization.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

// Used for POST / PUT requests (no id from client)
public record OrganizationRequest(
        @NotBlank(message = "Organization name is required")
        String organizationName,
        String organizationDescription,
        @NotBlank(message = "Organization Code is required")
        String organizationCode,
        LocalDateTime createdDate){}