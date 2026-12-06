package edu.chronicle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class JournalLimitTest {
    @TempDir
    Path tempDir;

    @Test
    void returnsLastNEntries() throws Exception {
        Path file = tempDir.resolve("journal.txt");
        Files.write(file, List.of("Первая", "Вторая", "Третья"));
        Journal journal = new Journal(file, Clock.systemUTC());
        
        assertEquals(List.of("Вторая", "Третья"), journal.list(2));
    }

    @Test
    void returnsAllWhenLimitExceedsSize() throws Exception {
        Path file = tempDir.resolve("journal.txt");
        Files.write(file, List.of("Первая", "Вторая", "Третья"));
        Journal journal = new Journal(file, Clock.systemUTC());
        
        assertEquals(List.of("Первая", "Вторая", "Третья"), journal.list(5));
    }

    @Test
    void emptyJournalReturnsEmpty() throws Exception {
        Path file = tempDir.resolve("journal.txt");
        Files.createFile(file);
        Journal journal = new Journal(file, Clock.systemUTC());
        
        assertTrue(journal.list(3).isEmpty());
    }

    @Test
    void zeroOrNegativeLimitThrows() throws Exception {
        Path file = tempDir.resolve("journal.txt");
        Files.createFile(file);
        Journal journal = new Journal(file, Clock.systemUTC());
        
        assertThrows(IllegalArgumentException.class, () -> journal.list(0));
        assertThrows(IllegalArgumentException.class, () -> journal.list(-1));
    }
}