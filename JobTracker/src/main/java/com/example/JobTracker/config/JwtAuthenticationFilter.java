package com.example.JobTracker.config;

import com.example.JobTracker.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    @Autowired
    private JwtService jwtService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) 
            throws ServletException, IOException {
        
        System.out.println("JWT Filter called for: " + request.getRequestURI());
        
        // Skip JWT processing for auth endpoints
        String path = request.getRequestURI();
        if (path.startsWith("/api/auth/")) {
            System.out.println("Skipping JWT for auth endpoint");
            filterChain.doFilter(request, response);
            return;
        }
        
        String authHeader = request.getHeader("Authorization");
        System.out.println("Authorization header: " + authHeader);
        
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            System.out.println("Token: " + token.substring(0, Math.min(20, token.length())) + "...");
            
            if (jwtService.validateToken(token)) {
                String email = jwtService.getEmailFromToken(token);
                String role = jwtService.getRoleFromToken(token);
                
                System.out.println("JWT Filter - Email: " + email + ", Role: " + role);
                
                // Role already has ROLE_ prefix from database
                List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(role));
                
                System.out.println("JWT Filter - Authorities: " + authorities);
                
                UsernamePasswordAuthenticationToken auth = 
                    new UsernamePasswordAuthenticationToken(email, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(auth);
                System.out.println("Authentication set successfully");
            } else {
                System.out.println("Token validation failed");
            }
        } else {
            System.out.println("No valid Authorization header found");
        }
        
        filterChain.doFilter(request, response);
    }
}