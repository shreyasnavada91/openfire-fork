package com.example.mqtt.webrtc;

import org.jivesoftware.openfire.session.ClientSession;
import org.jivesoftware.openfire.session.Session;
import org.jivesoftware.util.Log;
import org.xmpp.packet.IQ;
import org.xmpp.packet.JID;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class WebRTCSignaling {
    private static final Logger Log = LoggerFactory.getLogger(WebRTCSignaling.class);
    
    private ConcurrentHashMap<String, WebRTCSession> sessions;
    private AtomicInteger sessionIdCounter;
    
    public WebRTCSignaling() {
        this.sessions = new ConcurrentHashMap<>();
        this.sessionIdCounter = new AtomicInteger(0);
        Log.info("WebRTC Signaling initialized");
    }
    
    public String createSession(String clientJid) {
        int id = sessionIdCounter.incrementAndGet();
        String sessionId = "webrtc-" + id;
        WebRTCSession session = new WebRTCSession(sessionId, clientJid);
        sessions.put(sessionId, session);
        Log.info("Created WebRTC session: " + sessionId + " for: " + clientJid);
        return sessionId;
    }
    
    public WebRTCSession getSession(String sessionId) {
        return sessions.get(sessionId);
    }
    
    public void removeSession(String sessionId) {
        WebRTCSession session = sessions.remove(sessionId);
        if (session != null) {
            session.shutdown();
            Log.info("Removed WebRTC session: " + sessionId);
        }
    }
    
    public boolean hasActiveSession(String clientJid) {
        return sessions.values().stream()
                .anyMatch(session -> session.getClientJid().equals(clientJid));
    }
    
    public void handleOffer(String sessionId, String sdpOffer) {
        WebRTCSession session = getSession(sessionId);
        if (session != null) {
            session.setOffer(sdpOffer);
            Log.debug("Received SDP offer for session: " + sessionId);
        }
    }
    
    public void handleAnswer(String sessionId, String sdpAnswer) {
        WebRTCSession session = getSession(sessionId);
        if (session != null) {
            session.setAnswer(sdpAnswer);
            Log.debug("Received SDP answer for session: " + sessionId);
        }
    }
    
    public void handleCandidate(String sessionId, String candidate) {
        WebRTCSession session = getSession(sessionId);
        if (session != null) {
            session.addCandidate(candidate);
            Log.debug("Received ICE candidate for session: " + sessionId);
        }
    }
    
    public void shutdown() {
        Log.info("Shutting down WebRTC Signaling");
        sessions.values().forEach(WebRTCSession::shutdown);
        sessions.clear();
    }
}
