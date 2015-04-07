package com.example.mqtt.handler;

import org.xmpp.packet.Message;
import org.jivesoftware.util.Log;

public interface RouteHandler {
    String getName();
    void handleMessage(Message message);
    void initialize();
    void shutdown();
}
