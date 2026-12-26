package com.example.lsm.tree;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class LSMTreeManagerTest {
    @Test
    public void testAddSequenceNumber() throws IOException {
        Path segmentPath = Paths.get("/tmp/segments");
        assertDoesNotThrow(() -> new LSMTreeManager(segmentPath));
        var manager = new LSMTreeManager(segmentPath);
        manager.addSequenceNumber(1L);
    }
}