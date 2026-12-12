package com.solarsim.physics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds every body and advances them through time.
 */
public class Simulation {

    private final List<Body> bodies = new ArrayList<>();
    private double elapsedSeconds;

    public void addBody(Body body) {
        bodies.add(body);
    }

    public List<Body> getBodies() {
        return Collections.unmodifiableList(bodies);
    }

    public double getElapsedSeconds() {
        return elapsedSeconds;
    }

    /**
     * Advances the simulation by one time step.
     * Every velocity is updated first using the current positions, then every
     * body is moved (semi-implicit Euler integration).
     */
    public void step(double timeStep) {
        for (Body body : bodies) {
            Vector2D totalForce = Vector2D.ZERO;

            for (Body other : bodies) {
                // A body does not pull on itself
                if (body == other) {
                    continue;
                }
                totalForce = totalForce.add(Physics.gravitationalForce(body, other));
            }

            // Newton's second law rearranged: a = F / m
            Vector2D acceleration = totalForce.scale(1.0 / body.getMass());
            body.accelerate(acceleration, timeStep);
        }

        for (Body body : bodies) {
            body.updatePosition(timeStep);
        }

        elapsedSeconds += timeStep;
    }

    /** Total linear momentum of the system (kg m/s). */
    public Vector2D totalMomentum() {
        Vector2D total = Vector2D.ZERO;
        for (Body body : bodies) {
            total = total.add(body.getVelocity().scale(body.getMass()));
        }
        return total;
    }

    /** The heaviest body, which the others orbit (the Sun). Null if there are no bodies. */
    public Body getCentralBody() {
        Body heaviest = null;
        for (Body body : bodies) {
            if (heaviest == null || body.getMass() > heaviest.getMass()) {
                heaviest = body;
            }
        }
        return heaviest;
    }
}
