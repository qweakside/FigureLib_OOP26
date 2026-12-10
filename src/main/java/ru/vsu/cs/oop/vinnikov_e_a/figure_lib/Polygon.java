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
            if ((i + 1) % vertices.size() == 0) {
                nextIndex = 0;
            }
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

    public double getArea() {
        double sum = 0;
        for (int i = 0; i < vertices.size(); i++) {
            Point p1 = vertices.get(i);
            Point p2 = vertices.get((i + 1) % vertices.size());
            sum += (p1.getX() * p2.getY()) - (p2.getX() * p1.getY());
        }
        return Math.abs(sum) / 2.0;
    }
}