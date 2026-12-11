package com.service.organization.controller;

import com.service.organization.dto.OrganizationRequest;
import com.service.organization.dto.OrganizationResponse;
import com.service.organization.service.OrganizationInterface;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/organizations")
public class OrganizationController {
    private final OrganizationInterface organizationService;

    @PostMapping
    public ResponseEntity<OrganizationResponse> createOrganization(@Valid @RequestBody OrganizationRequest organization) {
        OrganizationResponse savedOrg = organizationService.create(organization);
        return new ResponseEntity<>(savedOrg, HttpStatus.CREATED);
    }

    @GetMapping("{organizationCode}")
    public ResponseEntity<OrganizationResponse> getOrganization(@PathVariable String organizationCode) {
        OrganizationResponse organization = organizationService.getOrganization(organizationCode);
        return new ResponseEntity<>(organization, HttpStatus.OK);
    }
    
}
