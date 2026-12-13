package com.solarsim.render;

import com.solarsim.Constants;

/**
 * Converts world coordinates (metres) into screen coordinates (pixels).
 * The camera looks at a world point (centreX, centreY), which is drawn in the
 * middle of the canvas.
 */
public class Camera {

    private double scale = Constants.DEFAULT_SCALE; // pixels per metre
    private double centreX;
    private double centreY;
    private double viewWidth;
    private double viewHeight;

    public void setViewSize(double width, double height) {
        this.viewWidth = width;
        this.viewHeight = height;
    }

    public double toScreenX(double worldX) {
        return (worldX - centreX) * scale + viewWidth / 2;
    }

    public double toScreenY(double worldY) {
        return (worldY - centreY) * scale + viewHeight / 2;
    }

    public double getScale() {
        return scale;
    }

    /** Current zoom relative to the default (1.0 = default). */
    public double getZoomLevel() {
        return scale / Constants.DEFAULT_SCALE;
    }
}
