package com.solarsim.physics;

import com.solarsim.Constants;
import javafx.scene.paint.Color;

/**
 * Builds the Sun and the eight planets.
 * Each planet starts on the positive x axis, moving along the y axis.
 */
public final class SolarSystemFactory {

    private SolarSystemFactory() {
        // Static factory methods only
    }

    public static Simulation createSolarSystem() {
        Simulation simulation = new Simulation();

        Body sun = new Body("Sun", Vector2D.ZERO, Vector2D.ZERO,
                1.989e30, 20, Color.rgb(255, 200, 0));
        simulation.addBody(sun);

        // Arguments: name, distance (AU), orbital speed (m/s), mass (kg), display radius (px), colour
        simulation.addBody(planet("Mercury", 0.387, 47400, 3.285e23, 3, Color.rgb(169, 169, 169)));
        simulation.addBody(planet("Venus", 0.723, 35020, 4.867e24, 6, Color.rgb(255, 198, 100)));
        simulation.addBody(planet("Earth", 1.0, 29783, 5.972e24, 6, Color.rgb(100, 149, 237)));
        simulation.addBody(planet("Mars", 1.524, 24077, 6.390e23, 4, Color.rgb(188, 74, 0)));
        simulation.addBody(planet("Jupiter", 5.203, 13060, 1.898e27, 12, Color.rgb(201, 144, 57)));
        simulation.addBody(planet("Saturn", 9.537, 9690, 5.683e26, 10, Color.rgb(210, 180, 120)));
        simulation.addBody(planet("Uranus", 19.19, 6800, 8.681e25, 8, Color.rgb(173, 216, 230)));
        simulation.addBody(planet("Neptune", 30.07, 5430, 1.024e26, 8, Color.rgb(63, 84, 186)));

        // The planets start with a combined momentum, which would make the whole
        // system slowly drift across the screen. Giving the Sun an equal and
        // opposite momentum keeps the centre of mass still.
        Vector2D planetMomentum = simulation.totalMomentum();
        sun.setVelocity(planetMomentum.scale(-1.0 / sun.getMass()));

        return simulation;
    }

    private static Body planet(String name, double distanceAu, double orbitalSpeed,
                               double mass, double displayRadius, Color color) {
        Vector2D position = new Vector2D(distanceAu * Constants.AU, 0);
        Vector2D velocity = new Vector2D(0, orbitalSpeed);
        return new Body(name, position, velocity, mass, displayRadius, color);
    }
}
