package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.OrgDetails;
import com.example.demo.Repository.OrgDetailsRepository;

@Service
public class OrgDetailsService {
    @Autowired
    private OrgDetailsRepository orgDetailsRepository;

    public OrgDetails saveOrgDetails(OrgDetails orgDetails) {
        return orgDetailsRepository.save(orgDetails);
    }
}
