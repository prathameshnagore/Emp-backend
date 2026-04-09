package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Register;
import com.example.demo.Repository.RegisterRepository;

@Service
public class RegisterService {
    @Autowired
    private RegisterRepository registerRepository;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean emailExists(String email) {
        return registerRepository.existsByEmail(email);
    }

    public Register saveRegister(Register register) {
        register.setPassword(passwordEncoder.encode(register.getPassword()));
        return registerRepository.save(register);
    }

    public List<Register> getAllRegisters() {
        return registerRepository.findAll();
    }

}
