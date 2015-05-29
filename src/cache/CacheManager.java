package com.example.mqtt.cache;

import org.jivesoftware.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class CacheManager<K, V> {
    private static final Logger Log = LoggerFactory.getLogger(CacheManager.class);
    
    private ConcurrentHashMap<K, CacheEntry<V>> cache;
    private long defaultTTL;
    
    public CacheManager(long defaultTTL) {
        this.cache = new ConcurrentHashMap<>();
        this.defaultTTL = defaultTTL;
        Log.info("Cache Manager initialized with TTL: " + defaultTTL + "ms");
    }
    
    public void put(K key, V value) {
        CacheEntry<V> entry = new CacheEntry<>(value, System.currentTimeMillis(), defaultTTL);
        cache.put(key, entry);
    }
    
    public V get(K key) {
        CacheEntry<V> entry = cache.get(key);
        if (entry != null && !entry.isExpired()) {
            return entry.getValue();
        }
        cache.remove(key);
        return null;
    }
    
    public void remove(K key) {
        cache.remove(key);
    }
    
    public void clear() {
        cache.clear();
    }
    
    private static class CacheEntry<V> {
        private V value;
        private long createdAt;
        private long ttl;
        
        public CacheEntry(V value, long createdAt, long ttl) {
            this.value = value;
            this.createdAt = createdAt;
            this.ttl = ttl;
        }
        
        public V getValue() { return value; }
        public boolean isExpired() {
            return System.currentTimeMillis() - createdAt > ttl;
        }
    }
}
