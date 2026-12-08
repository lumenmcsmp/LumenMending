package com.legobmw99.BetterThanMending.core;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HoldRampTest {
    @Test
    void eachRepeatDoublesUpToTheCap() {
        assertEquals(40, HoldRamp.allowed(40, 1000, 0));
        assertEquals(80, HoldRamp.allowed(40, 1000, 1));
        assertEquals(320, HoldRamp.allowed(40, 1000, 3));
        assertEquals(1000, HoldRamp.allowed(40, 1000, 5));
        assertEquals(1000, HoldRamp.allowed(40, 1000, 500));
    }

    @Test
    void neverBelowTheBaseEvenWithASmallCap() {
        assertEquals(40, HoldRamp.allowed(40, 10, 4));
        assertEquals(40, HoldRamp.allowed(40, 1000, -3));
    }

    @Test
    void aHeldButtonBuildsAStreakAndAPauseResetsIt() {
        HoldRamp r = new HoldRamp();
        UUID a = UUID.randomUUID(), b = UUID.randomUUID();
        assertEquals(0, r.next(a, 100));
        assertEquals(1, r.next(a, 104));
        assertEquals(2, r.next(a, 108));
        assertEquals(0, r.next(b, 108), "another player has their own streak");
        assertEquals(0, r.next(a, 108 + HoldRamp.GAP_TICKS + 1), "a pause starts over");
        assertEquals(1, r.next(a, 120));
        assertEquals(0, r.next(a, 5), "time going backwards (new world) starts over");
        r.forget(a);
        assertEquals(0, r.next(a, 6));
    }
}
