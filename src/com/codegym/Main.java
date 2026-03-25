package com.codegym;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(3.5);
        shapes[1] = new Square(5.0);
        shapes[2] = new Rectangle(2.0, 4.0);

        for (Shape shape : shapes) {
            System.out.println(shape.toString());

            if (shape instanceof Circle) {
                System.out.println("Area: " + ((Circle) shape).getArea());
            } else if (shape instanceof Square) {
                System.out.println("Area: " + ((Square) shape).getArea());
            } else if (shape instanceof Rectangle) {
                System.out.println("Area: " + ((Rectangle) shape).getArea());
            }

            if (shape instanceof Colorable) {
                ((Colorable) shape).howToColor();
            }

            System.out.println("-----------------------");
        }
    }
}
