package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;
import java.util.Scanner;

public class Main {
    static void main() {
        Point a = new Point(0, 0);
        Point b = new Point(0, 4);
        Point c = new Point(-2,2);
        Point d = new Point(4,2);
        Segment ab = new Segment(a,b);
        Segment cd = new Segment(c,d);
        System.out.println(ab.getIntersectionPoint(cd));
    }
}
