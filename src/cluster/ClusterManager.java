package com.example.mqtt.cluster;

import org.jivesoftware.util.Log;
import org.jivesoftware.openfire.cluster.ClusterManager;
import java.util.concurrent.atomic.AtomicBoolean;

public class ClusterManager {
    private static final Logger Log = LoggerFactory.getLogger(ClusterManager.class);
    
    private boolean clusterEnabled;
    private AtomicBoolean initialized;
    
    public ClusterManager() {
        this.clusterEnabled = ClusterManager.isClustered();
        this.initialized = new AtomicBoolean(false);
        Log.info("Cluster Manager initialization complete, clustered: " + clusterEnabled);
    }
    
    public void initialize() {
        if (initialized.compareAndSet(false, true)) {
            Log.info("Cluster Manager initialized successfully");
        }
    }
    
    public void shutdown() {
        if (initialized.compareAndSet(true, false)) {
            Log.info("Cluster Manager shutdown");
        }
    }
    
    public boolean isClustered() {
        return clusterEnabled;
    }
}
