package com.solarsim.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.solarsim.Constants;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

class PhysicsTest {

    private static final double SUN_MASS = 1.989e30;
    private static final double EARTH_MASS = 5.972e24;

    private static Body bodyAt(double x, double y, double mass) {
        return new Body("Test body", new Vector2D(x, y), Vector2D.ZERO, mass, 1, Color.WHITE);
    }

    @Test
    void sunEarthForceMatchesNewtonsLaw() {
        Body sun = bodyAt(0, 0, SUN_MASS);
        Body earth = bodyAt(Constants.AU, 0, EARTH_MASS);

        double force = Physics.gravitationalForce(earth, sun).length();

        // About 3.54 x 10^22 newtons
        assertEquals(3.54e22, force, 0.01e22);
    }

    @Test
    void forcePointsTowardsTheOtherBody() {
        Body sun = bodyAt(0, 0, SUN_MASS);
        Body earth = bodyAt(Constants.AU, 0, EARTH_MASS);

        Vector2D force = Physics.gravitationalForce(earth, sun);

        assertTrue(force.getX() < 0, "Earth should be pulled in the -x direction, towards the Sun");
        assertEquals(0, force.getY(), 1e-6);
    }

    @Test
    void forcesObeyNewtonsThirdLaw() {
        Body a = bodyAt(1e10, -3e10, 5e25);
        Body b = bodyAt(-2e10, 4e10, 7e27);

        Vector2D onA = Physics.gravitationalForce(a, b);
        Vector2D onB = Physics.gravitationalForce(b, a);
        double tolerance = onA.length() * 1e-12;

        assertEquals(-onA.getX(), onB.getX(), tolerance);
        assertEquals(-onA.getY(), onB.getY(), tolerance);
    }

    @Test
    void doublingTheDistanceQuartersTheForce() {
        Body sun = bodyAt(0, 0, SUN_MASS);
        Body near = bodyAt(Constants.AU, 0, EARTH_MASS);
        Body far = bodyAt(2 * Constants.AU, 0, EARTH_MASS);

        double nearForce = Physics.gravitationalForce(near, sun).length();
        double farForce = Physics.gravitationalForce(far, sun).length();

        assertEquals(nearForce / 4, farForce, nearForce * 1e-12);
    }

    @Test
    void bodiesAtTheSamePositionExertNoForce() {
        Body a = bodyAt(5, 5, SUN_MASS);
        Body b = bodyAt(5, 5, EARTH_MASS);

        assertEquals(0, Physics.gravitationalForce(a, b).length(), 0);
    }
}
