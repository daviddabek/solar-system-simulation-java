package com.solarsim.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class Vector2DTest {

    private static final double DELTA = 1e-12;

    @Test
    void addCombinesComponents() {
        Vector2D result = new Vector2D(1, 2).add(new Vector2D(3, -5));

        assertEquals(4, result.getX(), DELTA);
        assertEquals(-3, result.getY(), DELTA);
    }

    @Test
    void subtractFindsTheDifference() {
        Vector2D result = new Vector2D(5, 5).subtract(new Vector2D(2, 7));

        assertEquals(3, result.getX(), DELTA);
        assertEquals(-2, result.getY(), DELTA);
    }

    @Test
    void scaleMultipliesBothComponents() {
        Vector2D result = new Vector2D(2, -3).scale(4);

        assertEquals(8, result.getX(), DELTA);
        assertEquals(-12, result.getY(), DELTA);
    }

    @Test
    void lengthUsesPythagoras() {
        assertEquals(5, new Vector2D(3, 4).length(), DELTA);
    }

    @Test
    void distanceToMeasuresBetweenPoints() {
        assertEquals(5, new Vector2D(1, 1).distanceTo(new Vector2D(4, 5)), DELTA);
    }

    @Test
    void normalizeGivesLengthOne() {
        Vector2D unit = new Vector2D(10, -24).normalize();

        assertEquals(1, unit.length(), DELTA);
        assertEquals(10.0 / 26, unit.getX(), DELTA);
        assertEquals(-24.0 / 26, unit.getY(), DELTA);
    }

    @Test
    void normalizeOfZeroVectorIsZero() {
        assertSame(Vector2D.ZERO, Vector2D.ZERO.normalize());
    }
}
