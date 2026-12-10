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
    public Point GetStart(){
        return this.start;
    }
    public Point GetEnd(){
        return this.end;
    }
    public double getLength(){
        return start.distanceTo(end);
    }
    public Vector toVector(){
        return new Vector(start, end);
    }
    public boolean contains(Point p){
        if (Math.abs(new Vector(start, end).cross(new Vector(start, p))) < Point.EPS){
            return (start.distanceTo(end)-start.distanceTo(p)-p.distanceTo(end)<Point.EPS);
        }
        return false;
    }
    @Override
    public String toString() {
        return "[ "+this.start+" -> "+this.end+" ]";
    }

}
