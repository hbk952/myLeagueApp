package com.example.football.cache;

import com.example.football.model.Standing;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FootballCache {

    private final Map<String, Standing> cache = new ConcurrentHashMap<>();

    public void put(String key, Standing data) {
        cache.put(key.toLowerCase(), data);
    }

    public Standing get(String key) {
        return cache.get(key.toLowerCase());
    }

    public boolean contains(String key) {
        return cache.containsKey(key.toLowerCase());
    }
}
