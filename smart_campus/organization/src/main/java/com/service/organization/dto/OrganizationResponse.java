package com.service.organization.dto;

import java.time.LocalDateTime;

public record OrganizationResponse(
        Long id,
        String organizationName,
        String organizationDescription,
        String organizationCode,
        LocalDateTime createdDate){}