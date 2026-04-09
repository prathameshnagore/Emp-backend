package com.example.demo.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.JoinOrganization;
@Repository
public interface JoinOrganizationRepository extends JpaRepository<JoinOrganization, UUID> {
    
}
