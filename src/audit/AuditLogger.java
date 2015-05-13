package com.example.mqtt.audit;

import org.jivesoftware.util.Log;
import org.jivesoftware.util.EventListener;
import org.jivesoftware.openfire.session.Session;
import org.xmpp.packet.Packet;

import java.util.Date;

public class AuditLogger implements EventListener<Packet> {
    private static final Logger Log = LoggerFactory.getLogger(AuditLogger.class);
    
    @Override
    public void onEvent(Packet event) {
        try {
            String source = event.getFrom() != null ? event.getFrom().toString() : "unknown";
            String destination = event.getTo() != null ? event.getTo().toString() : "unknown";
            String packetType = event.getClass().getSimpleName();
            
            Log.audit("Packet: " + packetType + " from " + source + " to " + destination);
        } catch (Exception e) {
            Log.error("Audit logging error: " + e.getMessage());
        }
    }
    
    public void logConnection(String user, String action) {
        Log.audit("User " + user + " - " + action + " at " + new Date());
    }
}
