package com.solarsim.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import com.solarsim.Constants;
import org.junit.jupiter.api.Test;

class SimulationTest {

    private static final double DAYS_PER_YEAR = 365.25;

    private static Body find(Simulation simulation, String name) {
        for (Body body : simulation.getBodies()) {
            if (body.getName().equals(name)) {
                return body;
            }
        }
        fail("No body called " + name);
        return null;
    }

    private static void runForDays(Simulation simulation, double days) {
        int steps = (int) Math.round(days * Constants.SECONDS_PER_DAY / Constants.TIME_STEP);
        for (int i = 0; i < steps; i++) {
            simulation.step(Constants.TIME_STEP);
        }
    }

    @Test
    void earthReturnsToItsStartAfterOneYear() {
        Simulation simulation = SolarSystemFactory.createSolarSystem();
        Body sun = find(simulation, "Sun");
        Body earth = find(simulation, "Earth");
        Vector2D start = earth.getPosition().subtract(sun.getPosition());

        runForDays(simulation, DAYS_PER_YEAR);

        Vector2D end = earth.getPosition().subtract(sun.getPosition());
        double gapInAu = end.distanceTo(start) / Constants.AU;
        assertTrue(gapInAu < 0.02, "Earth ended " + gapInAu + " AU from where it started");
    }

    @Test
    void earthStaysAboutOneAuFromTheSun() {
        Simulation simulation = SolarSystemFactory.createSolarSystem();
        Body sun = find(simulation, "Sun");
        Body earth = find(simulation, "Earth");

        for (int day = 0; day < 10 * DAYS_PER_YEAR; day++) {
            runForDays(simulation, 1);
            double distanceInAu = earth.getPosition().distanceTo(sun.getPosition()) / Constants.AU;
            assertEquals(1.0, distanceInAu, 0.01, "Earth drifted out of orbit on day " + day);
        }
    }

    @Test
    void totalMomentumIsConserved() {
        Simulation simulation = SolarSystemFactory.createSolarSystem();
        Vector2D before = simulation.totalMomentum();

        runForDays(simulation, 5 * DAYS_PER_YEAR);

        Vector2D after = simulation.totalMomentum();
        // Compare against Jupiter's momentum, the largest in the system
        double tolerance = 1.898e27 * 13060 * 1e-9;
        assertEquals(before.getX(), after.getX(), tolerance);
        assertEquals(before.getY(), after.getY(), tolerance);
    }

    @Test
    void sunStartsWithMomentumCancellingThePlanets() {
        Simulation simulation = SolarSystemFactory.createSolarSystem();

        // Tiny compared with Jupiter's momentum (about 2.5 x 10^31 kg m/s)
        double tolerance = 1.898e27 * 13060 * 1e-12;
        assertEquals(0, simulation.totalMomentum().length(), tolerance);
    }

    @Test
    void centralBodyIsTheSun() {
        Simulation simulation = SolarSystemFactory.createSolarSystem();

        assertEquals("Sun", simulation.getCentralBody().getName());
    }

    @Test
    void elapsedTimeGrowsByEachStep() {
        Simulation simulation = SolarSystemFactory.createSolarSystem();

        simulation.step(Constants.TIME_STEP);
        simulation.step(Constants.TIME_STEP);

        assertEquals(2 * Constants.TIME_STEP, simulation.getElapsedSeconds(), 1e-9);
    }
}
