package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.OrgDetails;
import com.example.demo.Service.OrgDetailsService;

@RestController
@RequestMapping("/orgdetails")
@CrossOrigin(origins = "http://localhost:5173/")
public class OrgDetailsController {
    @Autowired
    private OrgDetailsService orgDetailsService;

    @PostMapping("/save")
    public ResponseEntity<String> saveOrgDetails(@RequestBody OrgDetails orgDetails) {
        orgDetailsService.saveOrgDetails(orgDetails);
        return ResponseEntity.ok("OrgDetails saved successfully");
    }
}
