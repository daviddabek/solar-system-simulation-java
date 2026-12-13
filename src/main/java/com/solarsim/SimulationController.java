package com.solarsim;

import com.solarsim.physics.Simulation;
import com.solarsim.physics.SolarSystemFactory;
import com.solarsim.render.Camera;

/**
 * Owns the running simulation and advances it in real time.
 *
 * Screens refresh at 60, 120 or 144 Hz, so instead of stepping once per frame
 * the controller works out how much simulated time is owed for the real time
 * that has passed, then runs that many fixed-size physics steps.
 */
public class SimulationController {

    /** Simulated days per real second (60 = one day per frame at 60 FPS, like the original). */
    private static final double DAYS_PER_SECOND = 60;

    /** Caps the real time handled in one frame, so a pause or stall can't cause a huge jump. */
    private static final double MAX_FRAME_SECONDS = 0.1;

    private final Camera camera;
    private final Simulation simulation;
    private double owedSimulationSeconds;

    public SimulationController(Camera camera) {
        this.camera = camera;
        this.simulation = SolarSystemFactory.createSolarSystem();
    }

    /** Called once per frame with the real time since the previous frame. */
    public void update(double realSeconds) {
        double frameSeconds = Math.min(realSeconds, MAX_FRAME_SECONDS);
        owedSimulationSeconds += frameSeconds * DAYS_PER_SECOND * Constants.SECONDS_PER_DAY;

        while (owedSimulationSeconds >= Constants.TIME_STEP) {
            simulation.step(Constants.TIME_STEP);
            owedSimulationSeconds -= Constants.TIME_STEP;
        }
    }

    public Simulation getSimulation() {
        return simulation;
    }

    public Camera getCamera() {
        return camera;
    }
}
