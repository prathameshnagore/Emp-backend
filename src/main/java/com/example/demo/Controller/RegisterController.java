package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Register;
import com.example.demo.Service.RegisterService;

@RequestMapping("/register")
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class RegisterController {
    @Autowired
    private RegisterService registerService;

    @PostMapping("/reg")
    public ResponseEntity<?> saveRegister(@RequestBody Register register) {
        if (registerService.emailExists(register.getEmail())) {
            return ResponseEntity.badRequest().body("Email already registered");
        }
        Register saved = registerService.saveRegister(register);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Register>> getAllRegisters() {
        List<Register> registers = registerService.getAllRegisters();
        return ResponseEntity.ok(registers);
    }

}
