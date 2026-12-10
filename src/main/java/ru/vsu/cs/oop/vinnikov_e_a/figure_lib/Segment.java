package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;

public class Segment {
    private final Point start;
    private final Point end;

    public Segment(Point start, Point end) {
        this.start = start;
        this.end = end;
        if (start.equalsWithEps(end)) {
            throw new IllegalArgumentException("Эти 2 точки не составляют отрезок");
        }
    }
    public Point getStart(){
        return this.start;
    }
    public Point getEnd(){
        return this.end;
    }
    public double getLength(){
        return start.distanceTo(end);
    }
    public Vector toVector(){
        return new Vector(start, end);
    }
    public boolean contains(Point p) {
        if (Math.abs(toVector().cross(new Vector(start, p))) < Point.EPS) {
            return Math.abs(start.distanceTo(p) + p.distanceTo(end) - getLength()) < Point.EPS;
        }
        return false;
    }
    @Override
    public String toString() {
        return "[ "+this.start+" -> "+this.end+" ]";
    }
    public boolean intersects(Segment other) {
        Vector v1 = this.toVector();
        Vector v2 = other.toVector();

        double d1 = v1.cross(new Vector(this.start, other.start));
        double d2 = v1.cross(new Vector(this.start, other.end));
        double d3 = v2.cross(new Vector(other.start, this.start));
        double d4 = v2.cross(new Vector(other.start, this.end));

        if (((d1 > Point.EPS && d2 < -Point.EPS) || (d1 < -Point.EPS && d2 > Point.EPS)) &&
                ((d3 > Point.EPS && d4 < -Point.EPS) || (d3 < -Point.EPS && d4 > Point.EPS))) {
            return true;
        }

        return (Math.abs(d1) < Point.EPS && this.contains(other.start)) ||
                (Math.abs(d2) < Point.EPS && this.contains(other.end)) ||
                (Math.abs(d3) < Point.EPS && other.contains(this.start)) ||
                (Math.abs(d4) < Point.EPS && other.contains(this.end));
    }
    public Point getIntersectionPoint(Segment other) {
        Vector v1 = this.toVector();
        Vector v2 = other.toVector();

        double denominator = v1.cross(v2);

        if (Math.abs(denominator) < Point.EPS) {
            return null;
        }

        Vector startDiff = new Vector(this.start, other.start);
        double t = startDiff.cross(v2) / denominator;
        double u = startDiff.cross(v1) / denominator;

        if (t >= -Point.EPS && t <= 1 + Point.EPS &&
                u >= -Point.EPS && u <= 1 + Point.EPS) {
            double x = this.start.getX() + t * (this.end.getX() - this.start.getX());
            double y = this.start.getY() + t * (this.end.getY() - this.start.getY());
            return new Point(x, y);
        }

        return null;
    }
}
