package com.example.studentcrud.auth;

import com.example.studentcrud.security.jwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class authController {

    @Autowired
    private jwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody loginRequest loginRequest) {

        String role;

        // 1. Simple validation logic (Admin vs User)
        if ("admin".equals(loginRequest.getUsername()) && "password".equals(loginRequest.getPassword())) {
            role = "ROLE_ADMIN"; // Standard Spring Security prefix
        } else if ("user".equals(loginRequest.getUsername()) && "password".equals(loginRequest.getPassword())) {
            role = "ROLE_USER";
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }

        // 2. Generate JWT token (Passing BOTH username and the defined role)
        // This matches the updated jwtUtil.generateToken(String username, String role)
        String token = jwtUtil.generateToken(loginRequest.getUsername(), role);

        loginResponse response = new loginResponse(token, loginRequest.getUsername());
        return ResponseEntity.ok(response);
    }


    @GetMapping("/validate")
    public ResponseEntity<String> validateToken(@RequestHeader("x-wis-token") String token) {
        try {
            // Remove 'Bearer ' prefix if present
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }

            String username = jwtUtil.extractUsername(token);

            if (username != null && jwtUtil.validateToken(token, username)) {
                // Also extract the role to show it in the validation message
                String role = jwtUtil.extractRole(token);
                return ResponseEntity.ok("Token is valid. User: " + username + " | Role: " + role);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token: " + e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
    }
}