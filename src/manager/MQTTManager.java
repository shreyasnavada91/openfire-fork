package com.example.mqtt;

import org.jivesoftware.util.Log;
import org.xmpp.component.Component;
import org.xmpp.component.ComponentException;
import org.xmpp.component.ComponentManagerFactory;

public class MQTTManager {
    private boolean initialized = false;
    
    public void initialize() {
        if (initialized) return;
        Log.info("MQTT Manager initializing...");
        initialized = true;
    }
    
    public void shutdown() {
        Log.info("MQTT Manager shutting down...");
        initialized = false;
    }
    
    public boolean isInitialized() {
        return initialized;
    }
}
