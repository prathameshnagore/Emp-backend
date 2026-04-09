package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class JoinOrganization {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    @JoinColumn(name = "organization_id")
    private String organization_id;

    // @JoinColumn(name = "employee_id")
    private String employee_id;
}
