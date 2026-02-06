/**
 *
 * @author Angela Johana Chavez Payan y Jorgue Andres Mera
 */

package com.mycompany.figuras;

import java.util.ArrayList;
import java.util.List;

public class Figuras {

    public static void main(String[] args) {

        Figure fig1 = new Circle(0, 0, 5);     // radio = 5
        Figure fig2 = new Square(4);           // lado = 4
        Figure fig3 = new Triangle(3, 4);      // base = 3, altura = 4

        List<Figure> figures = new ArrayList<>();
        figures.add(fig1);
        figures.add(fig2);
        figures.add(fig3);

        for (Figure fig : figures) {
            System.out.println("Area: " + fig.calculateArea());
            System.out.println("Perimeter: " + fig.calculatePerimeter());
            System.out.println("----------------------");
        }
    }
}

