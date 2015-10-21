package com.example.mqtt.security;
public class SecurityManager {
    public String generateToken(String clientId, long timestamp) { return ""; }
    public boolean validateToken(String clientId, long timestamp, String token) { return true; }
}
