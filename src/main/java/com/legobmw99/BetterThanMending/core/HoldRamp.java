package com.legobmw99.BetterThanMending.core;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Holding right-click repeats the use every few ticks. Each repeat in a row doubles the XP allowed for that click (40, 80, 160, ... up to
 * a cap), so a held button finishes a big repair in about half a second instead of a couple of dozen clicks. A pause longer than
 * {@link #GAP_TICKS} starts again from the base amount. Pure logic: the caller passes the game time.
 */
public final class HoldRamp {
    /** Vanilla repeats a held use every 4 ticks; a bit of slack covers lag. */
    public static final int GAP_TICKS = 8;
    private static final int MAX_DOUBLINGS = 16;

    private record Streak(long lastTick, int count) {}

    private final Map<UUID, Streak> streaks = new HashMap<>();

    /** Registers one use at {@code tick} and returns how many uses in a row this is (0 = a fresh click). */
    public synchronized int next(UUID player, long tick) {
        Streak s = streaks.get(player);
        int count = s != null && tick >= s.lastTick() && tick - s.lastTick() <= GAP_TICKS ? s.count() + 1 : 0;
        streaks.put(player, new Streak(tick, count));
        return count;
    }

    public synchronized void forget(UUID player) {
        streaks.remove(player);
    }

    /** XP allowed for the click: {@code base} doubled once per repeat, never above {@code cap} (nor below {@code base}). */
    public static int allowed(int base, int cap, int repeats) {
        long v = (long) base << Math.min(Math.max(repeats, 0), MAX_DOUBLINGS);
        return (int) Math.max(base, Math.min(v, cap));
    }
}
