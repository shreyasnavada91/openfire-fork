package com.example.mqtt.security;

import org.jivesoftware.util.Log;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Mac;
import java.util.Base64;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public class SecurityManager {
    private static final Logger Log = LoggerFactory.getLogger(SecurityManager.class);
    private String apiKey;
    private String apiSecret;
    
    public SecurityManager(String apiKey, String apiSecret) {
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
        Log.info("Security Manager initialized");
    }
    
    public String generateToken(String clientId, long timestamp) {
        try {
            String data = clientId + ":" + timestamp;
            Mac hmac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(apiSecret.getBytes(), "HmacSHA256");
            hmac.init(keySpec);
            byte[] rawHmac = hmac.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(rawHmac);
        } catch (Exception e) {
            Log.error("Token generation failed: " + e.getMessage());
            return null;
        }
    }
    
    public boolean validateToken(String clientId, long timestamp, String token) {
        String generatedToken = generateToken(clientId, timestamp);
        return generatedToken != null && generatedToken.equals(token);
    }
}
