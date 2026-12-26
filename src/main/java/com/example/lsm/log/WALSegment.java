package com.example.lsm.log;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WALSegment {
    private final Path segmentPath;
    private List<Long> sequenceNumbers = new ArrayList<>();

    public WALSegment(Path segmentPath) throws IOException {
        this.segmentPath = segmentPath;
        if (Files.exists(segmentPath)) {
            var lines = Files.readAllLines(segmentPath);
            for (var line : lines) {
                sequenceNumbers.add(Long.parseLong(line));
            }
        }
    }

    public void addSequenceNumber(long sequence) {
        sequenceNumbers.add(sequence);
    }

    public List<Long> getSequenceNumbers() {
        return sequenceNumbers;
    }
}
