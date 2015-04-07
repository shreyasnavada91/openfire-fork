package com.example.mqtt.route;

import org.jivesoftware.openfire.XMPPServer;
import org.jivesoftware.openfire.container.Plugin;
import org.jivesoftware.openfire.session.ClientSession;
import org.jivesoftware.openfire.session.Session;
import org.jivesoftware.openfire.handler.IQHandler;
import org.jivesoftware.util.Log;
import org.xmpp.packet.IQ;
import org.xmpp.packet.JID;
import org.xmpp.packet.Message;
import org.xmpp.packet.Packet;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class XMPPRouter {
    private static final Logger Log = LoggerFactory.getLogger(XMPPRouter.class);
    
    private XMPPServer server;
    private ExecutorService executor;
    private Map<String, RouteHandler> routeHandlers;
    
    public XMPPRouter(XMPPServer server) {
        this.server = server;
        this.executor = Executors.newCachedThreadPool();
        this.routeHandlers = new HashMap<>();
        Log.info("XMPP Router initialized");
    }
    
    public void routePacket(Packet packet) {
        executor.submit(() -> {
            try {
                processPacket(packet);
            } catch (Exception e) {
                Log.error("Error routing packet: " + e.getMessage(), e);
            }
        });
    }
    
    private void processPacket(Packet packet) {
        if (packet instanceof Message) {
            Message message = (Message) packet;
            handleIncomingMessage(message);
        } elif (packet instanceof IQ) {
            handleIQPacket((IQ) packet);
        }
    }
    
    private void handleIncomingMessage(Message message) {
        String from = message.getFrom();
        String to = message.getTo();
        String body = message.getBody();
        
        Log.debug("Processing message from " + from + " to " + to);
        
        if (body != null && !body.isEmpty()) {
            routeHandlers.values().forEach(handler -> handler.handleMessage(message));
        }
    }
    
    private void handleIQPacket(IQ iq) {
        Log.debug("Processing IQ packet: " + iq.toXML());
        // Process IQ packets for presence and roster operations
    }
    
    public void registerRouteHandler(RouteHandler handler) {
        routeHandlers.put(handler.getName(), handler);
        Log.info("Registered route handler: " + handler.getName());
    }
    
    public void shutdown() {
        Log.info("Shutting down XMPP Router");
        executor.shutdown();
        routeHandlers.clear();
    }
}
