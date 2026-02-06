package com.mycompany.figuras;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FigureTest {

    @Test
    public void testCircle() {
        Circle c = new Circle(0, 0, 5);

        assertEquals(Math.PI * 25, c.calculateArea(), 0.001);
        assertEquals(2 * Math.PI * 5, c.calculatePerimeter(), 0.001);
    }

    @Test
    public void testSquare() {
        Square s = new Square(4);

        assertEquals(16, s.calculateArea(), 0.001);
        assertEquals(16, s.calculatePerimeter(), 0.001);
    }

    @Test
    public void testTriangle() {
        Triangle t = new Triangle(3, 4);

        assertEquals(6, t.calculateArea(), 0.001);
        assertEquals(12, t.calculatePerimeter(), 0.001); 
        // 3 + 4 + 5 = 12
    }
}
