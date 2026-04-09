package com.example.demo.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Register;

@Repository
public interface RegisterRepository extends JpaRepository <Register, UUID> {
    boolean existsByEmail(String email);
    Optional<Register> findByEmail(String email);
}
