package dev.lumenmc.mending.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** Plain Gson config at config/lumenmending.json. Read by the server (and client for the swing prediction). */
public class MendingConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /** Lazy, so the loading logic can be tested without a running Fabric loader. */
    private static final class Holder {
        static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("lumenmending.json");
        static final MendingConfig INSTANCE = load(PATH);
    }

    public static MendingConfig get() {
        return Holder.INSTANCE;
    }

    /** Max XP points spent per right-click. Original mod: 2 (20 on the "fast track"). */
    public int xpPerClick = 40;
    /** Spend only as much XP as the item still needs, so one click can finish the repair. */
    public boolean capToNeeded = true;
    /** Holding right-click doubles the XP per click on every repeat, up to {@link #holdMaxXp}. */
    public boolean holdRamp = true;
    /** The most XP one click may spend while the button is held. */
    public int holdMaxXp = 1000;
    /** Stop to leave the player at least this many XP points. */
    public int minXpLeft = 0;
    /** Require sneaking (original behaviour). */
    public boolean requireSneak = true;

    public void clamp() {
        xpPerClick = Math.max(1, Math.min(xpPerClick, 1000));
        minXpLeft = Math.max(0, Math.min(minXpLeft, 10000));
        holdMaxXp = Math.max(xpPerClick, Math.min(holdMaxXp, 10000));
    }

    /** Reads (and completes) the file. A file that cannot be read or parsed is left exactly as the user wrote it. */
    static MendingConfig load(Path path) {
        MendingConfig c = null;
        boolean broken = false;
        try {
            ConfigMigration.migrate(path.getParent(), "betterthanmending.json", path.getFileName().toString());
            if (Files.exists(path)) {
                c = GSON.fromJson(Files.readString(path), MendingConfig.class);
            }
        } catch (Exception e) {
            broken = true;
            System.err.println("[LumenMending] bad config, using defaults (file left untouched): " + e);
        }
        if (c == null) {
            c = new MendingConfig();
        }
        c.clamp();
        if (!broken) {
            c.save(path);
        }
        return c;
    }

    public void save() {
        save(Holder.PATH);
    }

    private void save(Path path) {
        clamp();
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(this));
        } catch (Exception e) {
            System.err.println("[LumenMending] could not save config: " + e);
        }
    }
}
