package dev.lumenmc.mending.core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** One-time copy of the pre-rename config (betterthanmending.json) to lumenmending.json. */
public final class ConfigMigration {
    private ConfigMigration() {
    }

    /** Copies old to current if old exists and current does not. The old file is kept. Returns true if copied. */
    public static boolean migrate(Path configDir, String oldName, String newName) throws IOException {
        Path oldFile = configDir.resolve(oldName);
        Path newFile = configDir.resolve(newName);
        if (Files.exists(newFile) || !Files.exists(oldFile)) {
            return false;
        }
        Files.copy(oldFile, newFile);
        return true;
    }
}
