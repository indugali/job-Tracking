package com.example.JobTracker.controller;

import com.example.JobTracker.dto.AdminDashboardResponse;
import com.example.JobTracker.dto.UserDashboardResponse;
import com.example.JobTracker.entity.User;
import com.example.JobTracker.repository.UserRepository;
import com.example.JobTracker.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    @Autowired
    private DashboardService dashboardService;
    
    @Autowired
    private UserRepository userRepository;
    
    @GetMapping("/user")
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<UserDashboardResponse> getUserDashboard(Authentication auth) {
        System.out.println("User dashboard called by: " + (auth != null ? auth.getName() : "null"));
        System.out.println("User authorities: " + (auth != null ? auth.getAuthorities() : "null"));
        
        // Get user by email from authentication
        String userEmail = auth.getName();
        UserDashboardResponse response = dashboardService.getUserDashboardByEmail(userEmail);
        return ResponseEntity.ok(response);
    }
    
    // Debug endpoint to check authentication
    @GetMapping("/debug/auth")
    public ResponseEntity<String> debugAuth(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.ok("No authentication");
        }
        return ResponseEntity.ok("User: " + auth.getName() + ", Authorities: " + auth.getAuthorities());
    }
    
    // Debug endpoint to check user in database
    @GetMapping("/debug/user/{email}")
    public ResponseEntity<String> debugUser(@PathVariable String email) {
        try {
            User user = userRepository.findByEmail(email).orElse(null);
            if (user == null) {
                return ResponseEntity.ok("User not found: " + email);
            }
            return ResponseEntity.ok("User found: " + user.getEmail() + ", Role: " + user.getRole() + ", ID: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.ok("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<AdminDashboardResponse> getAdminDashboard(Authentication auth) {
        System.out.println("Admin dashboard called by: " + (auth != null ? auth.getName() : "null"));
        System.out.println("User authorities: " + (auth != null ? auth.getAuthorities() : "null"));
        AdminDashboardResponse response = dashboardService.getAdminDashboard();
        return ResponseEntity.ok(response);
    }
}