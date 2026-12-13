package com.solarsim.render;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.Random;

/**
 * Background of randomly placed stars. Positions are stored between 0 and 1,
 * so the stars spread out to fill the window whatever its size.
 */
public class Starfield {

    /** Fixed seed so the sky looks the same every run. */
    private static final long SEED = 7L;

    private final Star[] stars;

    public Starfield(int count) {
        Random random = new Random(SEED);
        stars = new Star[count];

        for (int i = 0; i < count; i++) {
            Star star = new Star();
            star.x = random.nextDouble();
            star.y = random.nextDouble();

            // Cubing a random number makes most stars tiny and only a few large
            double roll = random.nextDouble();
            star.size = 0.6 + roll * roll * roll * 2.0;
            star.brightness = 0.25 + random.nextDouble() * 0.6;
            star.color = pickTint(random);
            stars[i] = star;
        }
    }

    public void draw(GraphicsContext gc, double width, double height) {
        for (Star star : stars) {
            Color c = star.color;
            gc.setFill(new Color(c.getRed(), c.getGreen(), c.getBlue(), star.brightness));
            gc.fillOval(star.x * width - star.size / 2, star.y * height - star.size / 2, star.size, star.size);
        }
    }

    /** Most stars are white, with a few blue-white and a few warm ones. */
    private static Color pickTint(Random random) {
        double roll = random.nextDouble();
        if (roll < 0.15) {
            return Color.rgb(170, 200, 255);
        }
        if (roll < 0.25) {
            return Color.rgb(255, 225, 190);
        }
        return Color.WHITE;
    }

    private static class Star {
        double x;
        double y;
        double size;
        double brightness;
        Color color;
    }
}
