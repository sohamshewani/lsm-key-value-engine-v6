package com.example.lsm.log;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class LogBufferManagerTest {
    @Test
    public void testAppend() throws IOException {
        Path logPath = Paths.get("/tmp/logbuffer");
        assertDoesNotThrow(() -> new LogBufferManager(logPath));
        var manager = new LogBufferManager(logPath);
        manager.append(1L, new Value(new byte[10]));
    }
}