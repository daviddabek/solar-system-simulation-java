package com.solarsim;

/**
 * Physical constants and simulation settings shared across the project.
 */
public final class Constants {

    /** Newton's gravitational constant (N m^2 / kg^2). */
    public static final double GRAVITATIONAL_CONSTANT = 6.674e-11;

    /** One astronomical unit in metres (mean Earth-Sun distance). */
    public static final double AU = 1.496e11;

    /** Number of seconds in one Earth day. */
    public static final double SECONDS_PER_DAY = 60 * 60 * 24;

    /**
     * Length of one physics step in seconds (6 hours).
     * Smaller steps keep fast inner orbits, like Mercury's, stable.
     */
    public static final double TIME_STEP = SECONDS_PER_DAY / 4;

    private Constants() {
        // Holds constants only, so it is never instantiated
    }
}
