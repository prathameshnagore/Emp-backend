package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Register;
import com.example.demo.Repository.RegisterRepository;

@Service
public class UserService {

    @Autowired
    private RegisterRepository registerRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean authenticate(String email, String password) {
        return registerRepository.findByEmail(email)
                .map(user -> passwordEncoder.matches(password, user.getPassword()))
                .orElse(false);
    }

    public Register getUser(String email) {
        return registerRepository.findByEmail(email).orElse(null);
    }
    public boolean resetPassword(String email, String newPassword) {
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return false;
        }
        Register user = registerRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return false;
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        registerRepository.save(user);
        return true;
    }

    public boolean emailExists(String email) {
        return registerRepository.existsByEmail(email);
    }
}
