package com.solarsim.physics;

import com.solarsim.Constants;

/**
 * Newtonian gravity calculations.
 */
public final class Physics {

    private Physics() {
        // Static helper methods only
    }

    /**
     * Gravitational force that {@code other} exerts on {@code body}, using
     * F = G * m1 * m2 / r^2. The force points from body towards other.
     * Returns a zero vector if both bodies are at the same position.
     */
    public static Vector2D gravitationalForce(Body body, Body other) {
        // Direction from body to other
        Vector2D direction = other.getPosition().subtract(body.getPosition());

        // Distance between the two bodies
        double distance = direction.length();

        // Avoid dividing by zero
        if (distance == 0) {
            return Vector2D.ZERO;
        }

        // Size of the force
        double force = Constants.GRAVITATIONAL_CONSTANT * body.getMass() * other.getMass()
                / (distance * distance);

        // Unit direction vector multiplied by the size of the force
        Vector2D unitVector = direction.scale(1.0 / distance);
        return unitVector.scale(force);
    }
}
