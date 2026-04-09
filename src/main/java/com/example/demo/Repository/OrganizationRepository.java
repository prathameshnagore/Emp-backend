package com.example.demo.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Organization;
@Repository
public interface OrganizationRepository  extends JpaRepository<Organization, UUID> {
    boolean existsByName(String name);
}
