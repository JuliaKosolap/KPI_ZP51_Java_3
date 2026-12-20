package org.example.controller;

import org.example.model.Shape;
import org.example.model.ShapeModel;
import org.example.view.ShapeView;

public class ShapeController {
    ShapeModel model;
    ShapeView view;

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;
    }
    public void getShapes() {
        Shape[] shapes = model.getShapes();
        view.displayShapes(shapes
        );
    }
    public void showTotalArea() {
        double totalArea = model.calculateTotalArea();
        System.out.println("Total area: " + totalArea);
    }
}
