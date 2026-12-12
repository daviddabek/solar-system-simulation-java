package com.solarsim.physics;

import javafx.scene.paint.Color;

/**
 * A celestial body (star or planet) with a mass, position and velocity,
 * plus the size and colour it is drawn with.
 */
public class Body {

    private final String name;
    private final double mass;          // kilograms
    private final double displayRadius; // pixels
    private final Color color;

    private Vector2D position; // metres
    private Vector2D velocity; // metres per second

    public Body(String name, Vector2D position, Vector2D velocity,
                double mass, double displayRadius, Color color) {
        this.name = name;
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.displayRadius = displayRadius;
        this.color = color;
    }

    /** Changes the velocity by an acceleration over one time step (v = v + a * dt). */
    public void accelerate(Vector2D acceleration, double timeStep) {
        velocity = velocity.add(acceleration.scale(timeStep));
    }

    /** Moves the body by its velocity over one time step (p = p + v * dt). */
    public void updatePosition(double timeStep) {
        position = position.add(velocity.scale(timeStep));
    }

    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    public double getDisplayRadius() {
        return displayRadius;
    }

    public Color getColor() {
        return color;
    }

    public Vector2D getPosition() {
        return position;
    }

    public Vector2D getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector2D velocity) {
        this.velocity = velocity;
    }
}
