package com.service.organization.service;

import com.service.organization.dto.OrganizationRequest;
import com.service.organization.dto.OrganizationResponse;

public interface OrganizationInterface {
    OrganizationResponse create(OrganizationRequest request);
    OrganizationResponse getOrganization(String code);
}
