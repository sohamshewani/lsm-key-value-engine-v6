package com.example.lsm.keyvalue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class KeyTest {
    private Key key;

    @BeforeEach
    void setUp() {
        key = new Key();
    }

    @Test
    void testKeyCreation() {
        // Test the creation of a Key object
        key.setKeyBytes(new byte[]{1, 2, 3});
        assertArrayEquals(new byte[]{1, 2, 3}, key.getKeyBytes());
    }
}