package dev.lumenmc.mending.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class XpMathTest {
    @Test
    void spendingOnePointCostsExactlyOnePoint() {
        for (int level = 0; level < 200; level++) {
            for (int p = 1; p < XpMath.needed(level); p++) {
                float progress = p / (float) XpMath.needed(level);
                XpMath.Xp left = XpMath.spend(level, progress, 1);
                assertEquals(XpMath.total(level, progress) - 1, XpMath.total(left.level(), left.progress()), level + "+" + p);
                assertEquals(p - 1, Math.round(left.progress() * XpMath.needed(left.level())), level + "+" + p);
            }
        }
    }

    @Test
    void spendingCrossesLevelsAndStopsAtZero() {
        assertEquals(1395, XpMath.total(30, 0));
        XpMath.Xp left = XpMath.spend(30, 0, 107);
        assertEquals(new XpMath.Xp(29, 0), left);
        assertEquals(new XpMath.Xp(0, 0), XpMath.spend(2, 0, 5000));
    }

    @Test
    void veryHighLevelsAreNotCollapsed() {
        assertEquals(30000, XpMath.spend(30000, 0.5f, 40).level());
    }
}
