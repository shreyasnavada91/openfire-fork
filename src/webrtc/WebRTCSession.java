package com.example.mqtt.webrtc;

import org.jivesoftware.util.Log;
import java.util.ArrayList;
import java.util.List;

public class WebRTCSession {
    private String sessionId;
    private String clientJid;
    private String offer;
    private String answer;
    private List<String> iceCandidates;
    private long createdAt;
    private boolean active;
    
    public WebRTCSession(String sessionId, String clientJid) {
        this.sessionId = sessionId;
        this.clientJid = clientJid;
        this.offer = null;
        this.answer = null;
        this.iceCandidates = new ArrayList<>();
        this.createdAt = System.currentTimeMillis();
        this.active = true;
        Log.info("WebRTC Session created: " + sessionId);
    }
    
    public String getSessionId() { return sessionId; }
    public String getClientJid() { return clientJid; }
    public String getOffer() { return offer; }
    public String getAnswer() { return answer; }
    public List<String> getIceCandidates() { return iceCandidates; }
    public boolean isActive() { return active; }
    
    public void setOffer(String offer) { this.offer = offer; }
    public void setAnswer(String answer) { this.answer = answer; }
    public void addCandidate(String candidate) { iceCandidates.add(candidate); }
    public void invalidate() { active = false; }
    
    public void shutdown() {
        Log.info("WebRTC Session shutdown: " + sessionId);
        offer = null;
        answer = null;
        iceCandidates.clear();
        active = false;
    }
}
