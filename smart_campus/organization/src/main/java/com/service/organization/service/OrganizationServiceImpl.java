package com.service.organization.service;

import com.service.organization.dto.OrganizationRequest;
import com.service.organization.dto.OrganizationResponse;
import com.service.organization.entity.Organization;
import com.service.organization.exception.OrganizationCodeAlreadyExistsException;
import com.service.organization.exception.ResourceNotFoundException;
import com.service.organization.mapper.OrganizationMapper;
import com.service.organization.repository.OrganizationRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Getter
@Setter
@AllArgsConstructor
@Service
public class OrganizationServiceImpl implements OrganizationInterface{
    private final OrganizationRepository repository;
    @Override
    public OrganizationResponse create(OrganizationRequest request) {
        Optional<Organization> existingOrganization = repository.findByOrganizationCode(request.organizationCode());
        if(existingOrganization.isPresent()){
            throw new OrganizationCodeAlreadyExistsException(request.organizationCode());
        }
        Organization organization = OrganizationMapper.toOrganizationEntity(request);
        return OrganizationMapper.organizationResponseDto(repository.save(organization));
    }

    @Override
    public OrganizationResponse getOrganization(String code) {
        Organization organization = repository.findByOrganizationCode(code).orElseThrow(
                ()-> new ResourceNotFoundException("Organization", "organizationCode", code)
        );
        return OrganizationMapper.organizationResponseDto(organization);
    }
}
