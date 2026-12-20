package org.example.view;

import org.example.model.Shape;

public class ShapeView {
    public void displayShapes(Shape[] shapes) {
        for (Shape shape: shapes
             ) {
            System.out.println(shape);
        }
    }
}
