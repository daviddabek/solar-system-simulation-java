package com.solarsim.render;

import com.solarsim.SimulationController;
import com.solarsim.physics.Body;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;

/**
 * Draws the simulation onto a JavaFX Canvas every frame.
 *
 * A Canvas works like pygame's screen surface: it is "immediate mode", so the
 * whole picture is cleared and redrawn each frame through its GraphicsContext.
 */
public class SimulationRenderer {

    private static final int STAR_COUNT = 450;

    private final Canvas canvas;
    private final GraphicsContext gc;
    private final SimulationController controller;
    private final Starfield starfield = new Starfield(STAR_COUNT);

    public SimulationRenderer(Canvas canvas, SimulationController controller) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();
        this.controller = controller;
    }

    public void render(double deltaSeconds) {
        double width = canvas.getWidth();
        double height = canvas.getHeight();
        Camera camera = controller.getCamera();
        camera.setViewSize(width, height);

        drawBackground(width, height);
        starfield.draw(gc, width, height);

        for (Body body : controller.getSimulation().getBodies()) {
            drawBody(body, camera, width, height);
        }
    }

    private void drawBackground(double width, double height) {
        // Deep blue in the middle fading to near-black at the edges
        RadialGradient space = new RadialGradient(0, 0, width / 2, height / 2,
                Math.max(width, height) * 0.75, false, CycleMethod.NO_CYCLE,
                new Stop(0, Color.rgb(14, 18, 40)),
                new Stop(1, Color.rgb(3, 4, 12)));
        gc.setFill(space);
        gc.fillRect(0, 0, width, height);
    }

    private void drawBody(Body body, Camera camera, double width, double height) {
        double x = camera.toScreenX(body.getPosition().getX());
        double y = camera.toScreenY(body.getPosition().getY());
        double radius = body.getDisplayRadius();

        if (!isOnScreen(x, y, radius, width, height)) {
            return;
        }

        gc.setFill(body.getColor());
        gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
    }

    private boolean isOnScreen(double x, double y, double margin, double width, double height) {
        return x >= -margin && x <= width + margin && y >= -margin && y <= height + margin;
    }
}
