package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.JoinOrganization;
import com.example.demo.Service.JoinOrganizationService;

@RestController
@RequestMapping("/join-organization")
@CrossOrigin(origins = "http://localhost:5173/")
public class JoinOrganizationController {
    @Autowired
    private JoinOrganizationService joinOrganizationService;

    @PostMapping("/save")
    public ResponseEntity<JoinOrganization> saveJoinOrganization(@RequestBody JoinOrganization joinOrganization) {
        joinOrganizationService.saveJoinOrganization(joinOrganization);
        return ResponseEntity.ok(joinOrganization);
    }
}
