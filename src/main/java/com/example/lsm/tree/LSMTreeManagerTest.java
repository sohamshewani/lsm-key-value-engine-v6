package com.example.lsm.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LSMTreeManagerTest {
    private LSMTreeManager manager;

    @BeforeEach
    void setUp() {
        manager = new LSMTreeManager();
    }

    @Test
    void testLSMTreeManagerInitialization() {
        // Test the initialization of an LSMTreeManager object
        assertNotEquals(null, manager);
    }
}