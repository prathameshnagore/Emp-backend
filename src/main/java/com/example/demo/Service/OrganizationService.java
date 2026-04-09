package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Organization;
import com.example.demo.Repository.OrganizationRepository;

@Service
public class OrganizationService {
    @Autowired
    private OrganizationRepository organizationRepository;

    public Organization saveOrganization(Organization organization) {
        if (organizationRepository.existsByName(organization.getName())) return null;
        return organizationRepository.save(organization);
    }
    public Iterable<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }
}
