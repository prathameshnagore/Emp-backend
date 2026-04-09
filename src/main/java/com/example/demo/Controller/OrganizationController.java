package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.http.ResponseEntity;

import com.example.demo.Entity.Organization;
import com.example.demo.Service.OrganizationService;

@RestController
@RequestMapping("/organizations")
@CrossOrigin(origins = "http://localhost:5173/")
public class OrganizationController {
    @Autowired
    private OrganizationService organizationService;

    @PostMapping("/save")
    public ResponseEntity<?> saveOrganization(@RequestBody Organization organization) {
        Organization saved = organizationService.saveOrganization(organization);
        if (saved == null) {
            return ResponseEntity.badRequest().body("Organization name already exists");
        }
        return ResponseEntity.ok(saved);
    }
    @GetMapping("/all")
    public ResponseEntity<?> getAllOrganizations() {
        return ResponseEntity.ok(organizationService.getAllOrganizations());
    }
}
