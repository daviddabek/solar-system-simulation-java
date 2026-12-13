package com.solarsim;

import com.solarsim.render.Camera;
import com.solarsim.render.SimulationRenderer;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * JavaFX application class. Builds the window and runs the main loop.
 */
public class App extends Application {

    private SimulationController controller;
    private SimulationRenderer renderer;
    private long lastFrameTime;

    @Override
    public void start(Stage stage) {
        Camera camera = new Camera();
        controller = new SimulationController(camera);

        // A Canvas has a fixed size, so bind it to its pane to follow window resizes
        Canvas canvas = new Canvas();
        Pane canvasPane = new Pane(canvas);
        canvas.widthProperty().bind(canvasPane.widthProperty());
        canvas.heightProperty().bind(canvasPane.heightProperty());

        renderer = new SimulationRenderer(canvas, controller);

        Scene scene = new Scene(canvasPane, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT, Color.BLACK);

        stage.setTitle("Solar System Simulator");
        stage.setScene(scene);
        stage.show();

        startMainLoop();
    }

    /**
     * AnimationTimer calls handle() once per screen refresh, passing a timestamp
     * in nanoseconds. It replaces pygame's while loop and clock.tick().
     */
    private void startMainLoop() {
        AnimationTimer mainLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (lastFrameTime == 0) {
                    lastFrameTime = now;
                    return;
                }
                double deltaSeconds = (now - lastFrameTime) / 1e9;
                lastFrameTime = now;

                controller.update(deltaSeconds);
                renderer.render(deltaSeconds);
            }
        };
        mainLoop.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
