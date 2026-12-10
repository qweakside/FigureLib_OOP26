package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;

public class Point {
    private final double x;
    private final double y;
    public static final double EPS = 1e-9;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public boolean equalsWithEps(Point other) {
        if (other == null) {
            return false;
        }
        return Math.abs(this.x - other.x) < EPS && Math.abs(this.y - other.y) < EPS;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double distanceTo(Point other) {
        double dx = (this.x - other.x);
        double dy = (this.y - other.y);
        return Math.hypot(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
