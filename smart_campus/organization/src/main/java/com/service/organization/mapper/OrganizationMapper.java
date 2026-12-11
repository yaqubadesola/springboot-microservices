package com.service.organization.mapper;

import com.service.organization.dto.OrganizationRequest;
import com.service.organization.dto.OrganizationResponse;
import com.service.organization.entity.Organization;

public class OrganizationMapper {
    private OrganizationMapper() {}
    public  static OrganizationResponse organizationResponseDto(Organization organization){
        if (organization == null) return null;
        return new OrganizationResponse(
                organization.getId(),
                organization.getOrganizationName(),
                organization.getOrganizationDescription(),
                organization.getOrganizationCode(),
                organization.getCreatedDate()
        );
    }

    public  static Organization toOrganizationEntity(OrganizationRequest organizationRequest){
        Organization organization = new Organization();
        organization.setOrganizationName(organizationRequest.organizationName());
        organization.setOrganizationDescription(organizationRequest.organizationDescription());
        organization.setOrganizationCode(organizationRequest.organizationCode());
        organization.setCreatedDate(organizationRequest.createdDate());
        return organization;
    }


}

