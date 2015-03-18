package com.example.mqtt;

import org.jivesoftware.openfire.container.Plugin;
import org.jivesoftware.openfire.container.PluginManager;
import org.jivesoftware.openfire.XMPPServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MQTTPlugin implements Plugin {
    private static final Logger Log = LoggerFactory.getLogger(MQTTPlugin.class);
    private XMPPServer server;
    private MQTTManager manager;
    
    @Override
    public void initializePlugin(PluginManager manager, String pluginDirectory) {
        Log.info("Initializing MQTT Plugin v1.0");
        this.server = XMPPServer.getInstance();
        this.manager = new MQTTManager();
        Log.info("MQTT Plugin initialized successfully");
    }
    
    @Override
    public void destroyPlugin() {
        Log.info("Destroying MQTT Plugin");
        if (manager != null) {
            manager.shutdown();
        }
    }
}
