package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.JoinOrganization;
import com.example.demo.Repository.JoinOrganizationRepository;

@Service
public class JoinOrganizationService {
    @Autowired
    private JoinOrganizationRepository joinOrganizationRepository;

    public void saveJoinOrganization(JoinOrganization joinOrganization) {
        joinOrganizationRepository.save(joinOrganization);
    }

}
