package com.example.auth_service.dto; // Cek baris ini

public class AuthRequest {
    private String username;
    private String password;

    // --- CONSTRUCTOR ---
    public AuthRequest() {}

    // --- GETTER & SETTER MANUAL ---
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}