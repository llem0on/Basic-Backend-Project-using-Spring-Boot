package com.example.auth_service.controller; // Cek baris ini

import com.example.auth_service.dto.AuthRequest;
import com.example.auth_service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            String token = authService.login(request.getUsername(), request.getPassword());
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    // --- MANUAL AUTH RESPONSE (Tanpa Lombok) ---
    static class AuthResponse {
        private String token;

        // Constructor Manual
        public AuthResponse(String token) {
            this.token = token;
        }

        // Getter Manual
        public String getToken() {
            return token;
        }
    }
}