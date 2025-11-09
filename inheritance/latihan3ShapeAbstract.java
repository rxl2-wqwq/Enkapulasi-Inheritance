/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.inheritance;

/**
 *
 * @author Bravo 15
 */

abstract class Shape {
    public abstract double area();

    public abstract String getName();
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String getName() {
        return "Segitiga (alas =" + base + ", tinggi=" + height + ")";
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String getName() {
        return "Persegi Panjang (lebar =" + width + ", tinggi =" + height + ")";
    }
}

class Circle extends Shape {
    private double radius;
    private static final double PI = 3.14159;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return PI * radius * radius;
    }

    @Override
    public String getName() {
        return "Lingkaran (jari-jari =" + radius + ")";
    }
}

public class latihan3ShapeAbstract {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Triangle(19, 2),
                new Rectangle(8, 6),
                new Circle(6)
        };

        System.out.println("Perhitungan Luas per");
        double totalArea = 0;

        for (int i = 0; i < shapes.length; i++) {
            Shape shape = shapes[i];
            double luas = shape.area();
            totalArea += luas;
            System.out.printf(" %s Luas: %.2f\n", shape.getName(), luas);
        }
    }
}
