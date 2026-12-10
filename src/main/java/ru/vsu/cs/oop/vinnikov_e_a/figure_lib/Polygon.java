package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;
import java.util.List;
import java.util.ArrayList;

public final class Polygon {
    private final List<Point> vertices;

    public Polygon(List<Point> vertices) {
        if (vertices == null || vertices.size() < 3) {
            throw new IllegalArgumentException("Полигон должен иметь минимум 3 вершины");
        }
        this.vertices = List.copyOf(vertices);
    }

    public List<Segment> getEdges() {
        List<Segment> segments = new ArrayList<>();
        for (int i = 0; i < vertices.size(); i++) {
            int nextIndex = (i + 1) % vertices.size();
            segments.add(new Segment(vertices.get(i), vertices.get(nextIndex)));

        }
        return segments;
    }

    public double getPerimeter() {
        double rez = 0.0;
        for (Segment edge : getEdges())
            rez = rez + edge.getLength();
        return rez;
    }
    private double getSignedArea(){
        double sum = 0;
        for (int i = 0; i < vertices.size(); i++) {
            Point p1 = vertices.get(i);
            Point p2 = vertices.get((i + 1) % vertices.size());
            sum += (p1.getX() * p2.getY()) - (p2.getX() * p1.getY());
        }
        return sum / 2.0;
    }
    public double getArea() {
        return Math.abs(getSignedArea());
    }
    public boolean  isClockwise(){
        return getSignedArea() < -Point.EPS;
    }
    public Polygon normalizeOrientation(){
        if (isClockwise()){
            List<Point> copy = this.vertices.reversed();
            return new Polygon(copy);
        }
        return this;
    }
    public boolean contains(Point p){
        if (p==null)return false;
        boolean inside = false;
        for (Segment edge:getEdges()){
            if (edge.contains(p)){
                return true;
            }
            Point a=edge.getStart();
            Point b=edge.getEnd();
            boolean intersectsY = (a.getY() > p.getY()) != (b.getY() > p.getY());
            if (intersectsY){
                double xIntersect = a.getX() + (p.getY()-a.getY())*(b.getX()-a.getX())/(b.getY()-a.getY());
                if (p.getX()<xIntersect){
                    inside = !inside;
                }
            }
        }
        return inside;
    }
    public List<Point> getVertices() { return this.vertices; }
    @Override
    public String toString() {
        return "Polygon" + vertices;
    }
}