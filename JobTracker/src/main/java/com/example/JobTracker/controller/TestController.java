package com.example.JobTracker.controller;

import com.example.JobTracker.entity.Role;
import com.example.JobTracker.entity.User;
import com.example.JobTracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @PostMapping("/create-admin")
    public ResponseEntity<String> createAdmin() {
        // Check if admin already exists
        if (userRepository.findByEmail("admin@test.com").isPresent()) {
            return ResponseEntity.ok("Admin already exists");
        }
        
        User admin = new User();
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setEmail("admin@test.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ROLE_ADMIN);
        
        userRepository.save(admin);
        
        return ResponseEntity.ok("Admin created: admin@test.com / admin123");
    }
}