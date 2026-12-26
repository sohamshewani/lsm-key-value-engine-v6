package com.example.lsm.tree;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LSMTreeManager {
    private final ConcurrentHashMap<Long, WALSegment> segments = new ConcurrentHashMap<>();
    private final Lock lock = new ReentrantLock();

    public void addSequenceNumber(long sequence) throws IOException {
        try (var writer = Files.newBufferedWriter(segmentPath(), java.nio.charset.StandardCharsets.UTF_8)) {
            var segment = getOrAddSegment(sequence);
            writer.write(Long.toString(sequence));
            segments.put(sequence, segment);
        }
    }

    public List<Long> getAllSequenceNumbers() {
        return segments.keySet().stream().sorted().toList();
    }

    private WALSegment getOrAddSegment(long sequence) throws IOException {
        var segment = segments.get(sequence);
        if (segment == null) {
            segment = new WALSegment(segmentPath());
            segments.put(sequence, segment);
        }
        return segment;
    }

    private Path segmentPath() {
        // Placeholder for actual implementation to get the correct path based on sequence number
        throw new UnsupportedOperationException("Not implemented");
    }
}