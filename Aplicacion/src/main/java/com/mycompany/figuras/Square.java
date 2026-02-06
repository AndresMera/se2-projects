package com.mycompany.figuras;

public class Square extends Figure {

    public Square(double side) {
        super(side, 0);
    }

    @Override
    public double calculateArea() {
        return x1 * x1;
    }

    @Override
    public double calculatePerimeter() {
        return 4 * x1;
    }
}

