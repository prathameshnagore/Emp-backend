package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Register;
import com.example.demo.Service.UserService;
import com.example.demo.dto.ForgotPasswordRequest;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:5173/")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Register user) {
        if (!userService.authenticate(user.getEmail(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        Register loggedInUser = userService.getUser(user.getEmail());
        return ResponseEntity.ok(loggedInUser);
    }

    @PostMapping("/forgot-password/check-email")
    public ResponseEntity<?> checkEmail(@RequestBody ForgotPasswordRequest request) {
        if (!userService.emailExists(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email not found");
        }
        return ResponseEntity.ok("Email verified. You can now reset your password.");
    }

    @PostMapping("/forgot-password/reset")
    public ResponseEntity<?> resetPassword(@RequestBody ForgotPasswordRequest request) {
        if (!userService.emailExists(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email not found");
        }
        if (!userService.resetPassword(request.getEmail(), request.getNewPassword())) {
            return ResponseEntity.badRequest().body("Failed to reset password");
        }
        return ResponseEntity.ok("Password reset successfully");
    }

}
