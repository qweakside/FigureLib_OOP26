package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;

public class Vector {
    private final double dx;
    private final double dy;

    public Vector(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public Vector(Point from, Point to) {
        this.dx = to.getX() - from.getX();
        this.dy = to.getY() - from.getY();
    }

    public double getX() {
        return this.dx;
    }

    public double getY() {
        return this.dy;
    }

    public double getLength() {
        return Math.hypot(dx, dy);
    }

    public double dot(Vector other) {
        return this.dx * other.dx + this.dy * other.dy;
    }

    public double cross(Vector other) {
        return this.dx * other.dy - this.dy * other.dx;

    }
    @Override
    public String toString(){
        return "(" + this.dx + ", " + this.dy + ")";
    }
}
