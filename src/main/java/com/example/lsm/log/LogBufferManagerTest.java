package com.example.lsm.log;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LogBufferManagerTest {
    private LogBufferManager manager;

    @BeforeEach
    void setUp() {
        manager = new LogBufferManager();
    }

    @Test
    void testLogBufferManagerInitialization() {
        // Test the initialization of a LogBufferManager object
        assertNotEquals(null, manager);
    }
}