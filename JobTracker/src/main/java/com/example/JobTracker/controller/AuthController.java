package com.example.JobTracker.controller;

import com.example.JobTracker.dto.LoginRequest;
import com.example.JobTracker.dto.SignupRequest;
import com.example.JobTracker.dto.AuthResponse;
import com.example.JobTracker.entity.User;
import com.example.JobTracker.entity.Role;
import com.example.JobTracker.repository.UserRepository;
import com.example.JobTracker.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtService jwtService;
    
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        try {
            System.out.println("=== SIGNUP DEBUG ===");
            System.out.println("Email: " + request.getEmail());
            System.out.println("Role string from request: " + request.getRole());
            
            if (userRepository.existsByEmail(request.getEmail())) {
                return ResponseEntity.badRequest().body("Email already exists");
            }
            
            // Validate and get the role - ensure only valid roles are accepted
            Role userRole;
            if ("ROLE_ADMIN".equals(request.getRole())) {
                userRole = Role.ROLE_ADMIN;
                System.out.println("Creating ADMIN account");
            } else if ("ROLE_USER".equals(request.getRole())) {
                userRole = Role.ROLE_USER;
                System.out.println("Creating USER account");
            } else {
                // Default to USER if invalid role provided
                userRole = Role.ROLE_USER;
                System.out.println("Invalid role provided, defaulting to USER");
            }
            
            System.out.println("Final role to be saved: " + userRole);
            
            User user = new User(
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getFirstName(),
                request.getLastName(),
                userRole
            );
            
            System.out.println("User object created with role: " + user.getRole());
            userRepository.save(user);
            System.out.println("User saved to database with role: " + user.getRole());
            
            String token = jwtService.generateToken(user.getEmail(), user.getRole());
            
            AuthResponse response = new AuthResponse(token, user.getId(), user.getEmail(), user.getFirstName(), user.getLastName(), user.getRole());
            System.out.println("Response role: " + response.getRole());
            System.out.println("=== END SIGNUP DEBUG ===");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Signup failed: " + e.getMessage());
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);
                
            if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return ResponseEntity.badRequest().body("Invalid credentials");
            }
            
            String token = jwtService.generateToken(user.getEmail(), user.getRole());
            return ResponseEntity.ok(new AuthResponse(token, user.getId(), user.getEmail(), user.getFirstName(), user.getLastName(), user.getRole()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Login failed: " + e.getMessage());
        }
    }
    
    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin() {
        try {
            if (userRepository.existsByEmail("admin@jobtracker.com")) {
                return ResponseEntity.badRequest().body("Admin already exists");
            }
            
            User admin = new User(
                "admin@jobtracker.com",
                passwordEncoder.encode("admin123"),
                "Admin",
                "User",
                Role.ROLE_ADMIN
            );
            
            userRepository.save(admin);
            return ResponseEntity.ok("Admin user created: admin@jobtracker.com / admin123");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to create admin: " + e.getMessage());
        }
    }
    
    @PostMapping("/create-test-user")
    public ResponseEntity<?> createTestUser() {
        try {
            if (userRepository.existsByEmail("user@test.com")) {
                return ResponseEntity.badRequest().body("Test user already exists");
            }
            
            User user = new User(
                "user@test.com",
                passwordEncoder.encode("user123"),
                "Test",
                "User",
                Role.ROLE_USER
            );
            
            userRepository.save(user);
            return ResponseEntity.ok("Test user created: user@test.com / user123");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to create test user: " + e.getMessage());
        }
    }
}