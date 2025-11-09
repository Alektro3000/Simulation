package com.alektro3000.Simulation.PointUtils;

import java.awt.geom.Point2D;

public class PointUtils {
    public static Point2D.Double add(Point2D a, Point2D b) {
        return new Point2D.Double(a.getX() + b.getX(), a.getY() + b.getY());
    }

    public static Point2D.Double subtract(Point2D a, Point2D b) {
        return new Point2D.Double(a.getX() - b.getX(), a.getY() - b.getY());
    }

    public static Point2D.Double scale(Point2D a, double s) {
        return new Point2D.Double(a.getX() * s, a.getY() * s);
    }

    public static double dot(Point2D a, Point2D b) {
        return a.getX() * b.getX() + a.getY() * b.getY();
    }

    public static double length(Point2D a) {
        return Math.hypot(a.getX(), a.getY());
    }

    public static Point2D.Double normalize(Point2D a) {
        double len = length(a);
        return len == 0 ? new Point2D.Double(0, 0)
                : new Point2D.Double(a.getX() / len, a.getY() / len);
    }
}