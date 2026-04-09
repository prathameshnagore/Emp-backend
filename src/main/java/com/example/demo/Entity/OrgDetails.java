package com.example.demo.Entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class OrgDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID orgId;

    private String email;
    private String phone;
    private String address;
    private String employee_count;
    private String employee_id;

    @JoinColumn(name = "organization_id")
    private String organization_id;
}
