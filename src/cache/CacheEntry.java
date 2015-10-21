package com.example.mqtt.cache;
public class CacheEntry<V> {
    private V value;
    public boolean isExpired() { return false; }
}
