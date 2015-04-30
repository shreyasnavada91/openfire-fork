package com.example.mqtt.metrics;

import org.jivesoftware.util.Log;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ConcurrentHashMap;

public class MetricsCollector {
    private static final Logger Log = LoggerFactory.getLogger(MetricsCollector.class);
    
    private AtomicLong messageCount;
    private AtomicLong connectionCount;
    private AtomicLong errorCount;
    private ConcurrentHashMap<String, AtomicLong> topicCounts;
    
    public MetricsCollector() {
        this.messageCount = new AtomicLong(0);
        this.connectionCount = new AtomicLong(0);
        this.errorCount = new AtomicLong(0);
        this.topicCounts = new ConcurrentHashMap<>();
        Log.info("Metrics Collector initialized");
    }
    
    public void incrementMessages() { messageCount.incrementAndGet(); }
    public void incrementConnections() { connectionCount.incrementAndGet(); }
    public void incrementErrors() { errorCount.incrementAndGet(); }
    public void incrementTopic(String topic) {
        topicCounts.computeIfAbsent(topic, k -> new AtomicLong(0)).incrementAndGet();
    }
    
    public long getMessageCount() { return messageCount.get(); }
    public long getConnectionCount() { return connectionCount.get(); }
    public long getErrorCount() { return errorCount.get(); }
    public long getTopicCount(String topic) {
        AtomicLong count = topicCounts.get(topic);
        return count != null ? count.get() : 0;
    }
}
