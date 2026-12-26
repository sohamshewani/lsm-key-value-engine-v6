package com.example.lsm.log;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

public class LogBufferManager {
    private static final int BUFFER_SIZE = 1024 * 1024; // 1MB buffer size
    private Path logPath;
    private byte[] buffer;
    private AtomicInteger sequenceNumber;

    public LogBufferManager(Path logPath) throws IOException {
        this.logPath = logPath;
        this.buffer = new byte[BUFFER_SIZE];
        this.sequenceNumber = new AtomicInteger(0);
        Files.createDirectories(logPath.getParent());
        flushBuffer();
    }

    public void append(long key, Value value) throws IOException {
        int index = buffer.length - 1;
        while (index >= 0 && buffer[index] != 0) {
            --index;
        }
        if (index < 0 || index + 8 > buffer.length) {
            flushBuffer();
            index = buffer.length - 1;
            while (index >= 0 && buffer[index] != 0) {
                --index;
            }
        }

        long sequence = sequenceNumber.incrementAndGet();
        System.arraycopy(Long.toString(sequence).getBytes(), 0, buffer, index, Long.BYTES);
        index += Long.BYTES;
        System.arraycopy(Key.getKeyBytes(key), 0, buffer, index, Key.getKeyBytes(key).length);
        index += Key.getKeyBytes(key).length;
        System.arraycopy(value.getData(), 0, buffer, index, value.getData().length);

        if (index + 1 > buffer.length) {
            throw new IOException("Buffer overflow");
        }
    }

    private void flushBuffer() throws IOException {
        try (var writer = Files.newBufferedWriter(logPath, java.nio.charset.StandardCharsets.UTF_8)) {
            writer.write(new String(buffer));
        }
        buffer = new byte[BUFFER_SIZE];
    }
}
