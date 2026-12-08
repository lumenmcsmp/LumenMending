package dev.lumenmc.mending.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ConfigMigrationTest {
    @TempDir
    Path dir;

    @Test
    void copiesOldOnceAndKeepsIt() throws Exception {
        Files.writeString(dir.resolve("old.json"), "{\"xpPerClick\":7}");
        assertTrue(ConfigMigration.migrate(dir, "old.json", "new.json"));
        assertEquals("{\"xpPerClick\":7}", Files.readString(dir.resolve("new.json")));
        assertTrue(Files.exists(dir.resolve("old.json")));
    }

    @Test
    void neverOverwritesNew() throws Exception {
        Files.writeString(dir.resolve("old.json"), "old");
        Files.writeString(dir.resolve("new.json"), "new");
        assertFalse(ConfigMigration.migrate(dir, "old.json", "new.json"));
        assertEquals("new", Files.readString(dir.resolve("new.json")));
    }

    @Test
    void noOldNoop() throws Exception {
        assertFalse(ConfigMigration.migrate(dir, "old.json", "new.json"));
        assertFalse(Files.exists(dir.resolve("new.json")));
    }
}
