package com.example.lsm.keyvalue;

import org.junit.jupiter.api.Test;

public class KeyTest {
    @Test
    public void testEqualsAndHashCode() {
        Key key1 = new Key("key1");
        Key key2 = new Key("key1");
        Key key3 = new Key("key2");

        assert key1.equals(key2) : "key1 and key2 should be equal";
        assert !key1.equals(key3) : "key1 and key3 should not be equal";
        assert key1.hashCode() == key2.hashCode() : "hash codes of equal keys should be the same";
    }
}