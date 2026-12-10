package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;
import java.util.Scanner;

public class Main {
    static void main() {
        Point a = new Point(0, 0);
        Point b = new Point(0, 4);
        Point p = new Point(0,2);
        Segment c = new Segment(a,b);
        System.out.println(c.contains(p));
    }
}
