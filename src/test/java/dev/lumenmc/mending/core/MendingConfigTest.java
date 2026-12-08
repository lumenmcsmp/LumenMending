package dev.lumenmc.mending.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MendingConfigTest {
    @TempDir
    Path dir;

    @Test
    void aBrokenFileIsNotOverwritten() throws Exception {
        Path file = dir.resolve("lumenmending.json");
        String typo = "{\"minXpLeft\": 300, \"requireSneak\": false,, }";
        Files.writeString(file, typo);
        assertEquals(40, MendingConfig.load(file).xpPerClick);
        assertEquals(typo, Files.readString(file));
    }

    @Test
    void aMissingFileIsCreatedAndValuesAreClamped() throws Exception {
        Path file = dir.resolve("lumenmending.json");
        MendingConfig.load(file);
        assertTrue(Files.readString(file).contains("xpPerClick"));
        Files.writeString(file, "{\"xpPerClick\": -5}");
        assertEquals(1, MendingConfig.load(file).xpPerClick);
    }
}
