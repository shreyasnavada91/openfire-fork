package com.example.mqtt.gateway;

import org.jivesoftware.openfire.XMPPServer;
import org.jivesoftware.openfire.handler.IQHandler;
import org.jivesoftware.openfire.packet.IQ;
import org.jivesoftware.openfire.session.ClientSession;
import org.jivesoftware.openfire.session.Session;
import org.jivesoftware.util.Log;
import org.xmpp.packet.JID;
import org.xmpp.packet.Packet;
import org.xmpp.packet.PacketExtension;

import org.fusesource.mqtt.client.MQTT;
import org.fusesource.mqtt.client.Message;
import org.fusesource.mqtt.client.QoS;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class MQTTGateway {
    private static final int DEFAULT_PORT = 1883;
    private static final String DEFAULT_HOST = "localhost";
    
    private MQTT mqttClient;
    private String clientId;
    private InetAddress hostAddress;
    private String connectionUrl;
    
    public MQTTGateway(String clientId) {
        this.clientId = clientId;
        try {
            this.hostAddress = InetAddress.getLocalHost();
            this.connectionUrl = "tcp://" + hostAddress.getHostAddress() + ":" + DEFAULT_PORT;
            this.mqttClient = new MQTT();
            this.mqttClient.setHost(connectionUrl);
        } catch (UnknownHostException e) {
            Log.error("Failed to initialize MQTTGateway: " + e.getMessage());
        }
    }
    
    public void connect() {
        try {
            mqttClient.connect();
            Log.info("MQTT Gateway connected to: " + connectionUrl);
        } catch (Exception e) {
            Log.error("MQTT connection failed: " + e.getMessage());
        }
    }
    
    public void disconnect() {
        try {
            if (mqttClient != null && mqttClient.isConnected()) {
                mqttClient.disconnect();
                Log.info("MQTT Gateway disconnected");
            }
        } catch (Exception e) {
            Log.error("MQTT disconnect failed: " + e.getMessage());
        }
    }
    
    public void publish(String topic, byte[] payload, QoS qos) {
        try {
            if (mqttClient != null && mqttClient.isConnected()) {
                mqttClient.publish(topic, payload, qos, false);
            }
        } catch (Exception e) {
            Log.error("MQTT publish failed: " + e.getMessage());
        }
    }
    
    public void subscribe(String topic, QoS qos) {
        try {
            if (mqttClient != null && mqttClient.isConnected()) {
                mqttClient.subscribe(topic, qos);
                Log.info("Subscribed to topic: " + topic);
            }
        } catch (Exception e) {
            Log.error("MQTT subscribe failed: " + e.getMessage());
        }
    }
    
    public String getConnectionUrl() {
        return connectionUrl;
    }
}
