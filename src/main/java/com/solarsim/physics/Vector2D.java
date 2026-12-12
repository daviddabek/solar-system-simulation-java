package com.solarsim.physics;

/**
 * Immutable two-dimensional vector used for positions (m), velocities (m/s)
 * and forces (N). Every operation returns a new vector.
 */
public final class Vector2D {

    public static final Vector2D ZERO = new Vector2D(0, 0);

    private final double x;
    private final double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Vector2D add(Vector2D other) {
        return new Vector2D(x + other.x, y + other.y);
    }

    public Vector2D subtract(Vector2D other) {
        return new Vector2D(x - other.x, y - other.y);
    }

    public Vector2D scale(double factor) {
        return new Vector2D(x * factor, y * factor);
    }

    /** Length of the vector (Pythagoras' theorem). */
    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    /** Distance between the points described by two position vectors. */
    public double distanceTo(Vector2D other) {
        return subtract(other).length();
    }

    /** Vector of length 1 pointing the same way, or ZERO for a zero-length vector. */
    public Vector2D normalize() {
        double length = length();
        if (length == 0) {
            return ZERO;
        }
        return new Vector2D(x / length, y / length);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
