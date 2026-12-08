package dev.lumenmc.mending.core;

/**
 * Exact XP point arithmetic on (level, progress). The bar is a float, so the points in it are rounded (truncating loses one point on
 * values such as 15/22), and spending walks down level by level instead of rebuilding everything from one int total, which
 * saturates on very high levels.
 */
public final class XpMath {
    private XpMath() {
    }

    public record Xp(int level, float progress) {}

    /** Same table as vanilla {@code Player.getXpNeededForNextLevel}. */
    public static int needed(int level) {
        if (level >= 30) {
            return 112 + (level - 30) * 9;
        }
        return level >= 15 ? 37 + (level - 15) * 5 : 7 + level * 2;
    }

    /** XP points needed to reach {@code level} from zero (saturates at Integer.MAX_VALUE). */
    private static int forLevel(int level) {
        if (level <= 15) {
            return level * level + 6 * level;
        }
        double l = level;
        return (int) (level <= 31 ? 2.5 * l * l - 40.5 * l + 360 : 4.5 * l * l - 162.5 * l + 2220);
    }

    private static int inBar(int level, float progress) {
        return Math.round(progress * needed(level));
    }

    public static int total(int level, float progress) {
        return (int) Math.min(Integer.MAX_VALUE, (long) forLevel(level) + inBar(level, progress));
    }

    /** The state after removing {@code amount} points, never below zero. */
    public static Xp spend(int level, float progress, int amount) {
        long points = (long) inBar(level, progress) - amount;
        while (points < 0 && level > 0) {
            level--;
            points += needed(level);
        }
        return new Xp(level, Math.max(0, points) / (float) needed(level));
    }
}
