package com.mycompany.figuras;

public class Triangle extends Figure {

    public Triangle(double base, double height) {
        super(base, height);
    }

    @Override
    public double calculateArea() {
        return (x1 * y1) / 2;
    }

    @Override
    public double calculatePerimeter() {
        double hypotenuse = Math.sqrt((x1 * x1) + (y1 * y1));
        return x1 + y1 + hypotenuse;
    }
}

