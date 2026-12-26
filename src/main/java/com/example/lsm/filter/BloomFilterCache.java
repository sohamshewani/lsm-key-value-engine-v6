package com.example.lsm.filter;

import java.util.Set;
import java.util.HashSet;

public class BloomFilterCache {
    private final Set<Key> keys = new HashSet<>();

    public void addKey(Key key) {
        keys.add(key);
    }

    public boolean containsKey(Key key) {
        return keys.contains(key);
    }
}