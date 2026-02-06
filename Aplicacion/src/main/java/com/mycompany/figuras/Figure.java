package com.mycompany.figuras;

public abstract class Figure {

    protected double x1;
    protected double y1;

    public Figure(double x1, double y1) {
        this.x1 = x1;
        this.y1 = y1;
    }

    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}

