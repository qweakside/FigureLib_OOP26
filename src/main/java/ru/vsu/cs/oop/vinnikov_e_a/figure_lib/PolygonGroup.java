package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;
import java.util.List;

public class PolygonGroup {
    private final List<Polygon> polygons;
    public PolygonGroup(List<Polygon> polygons){
        if (polygons == null){this.polygons=List.of();}
        else {this.polygons=List.copyOf(polygons);}
    }
    public List<Polygon> getPolygons(){
        return polygons;
    }
    public boolean isEmpty(){
        return polygons.isEmpty();
    }
    public double getTotalArea(){
        double sum = 0;
        for (Polygon p : polygons)
            sum += p.getArea();
        return sum;
    }
    @Override
    public String toString(){
        return this.polygons.size()+"фигур общей площадью"+this.getTotalArea();
    }
}
