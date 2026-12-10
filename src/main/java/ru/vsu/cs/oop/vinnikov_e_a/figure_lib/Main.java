package ru.vsu.cs.oop.vinnikov_e_a.figure_lib;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {
        Polygon triangle = new Polygon(List.of(
                new Point(0, 0),
                new Point(3, 0),
                new Point(0, 4)
        ));
        System.out.println(triangle);
        System.out.println(triangle.contains(new Point(0,1)));
    }
}
