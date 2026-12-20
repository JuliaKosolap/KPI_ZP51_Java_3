package org.example.model;

import java.util.Arrays;
import java.util.Comparator;

public class ShapeModel {

    private final Shape[] shapes;

    public ShapeModel() {
        this.shapes = new Shape[10];
        this.shapes[0] = new Rectangle("red", 8, 6);
        this.shapes[1] = new Triangle("green", 7, 12);
        this.shapes[2] = new Circle("white", 10);
        this.shapes[3] = new Rectangle("blue", 12, 9);
        this.shapes[4] = new Rectangle("pink", 13, 7);
        this.shapes[5] = new Triangle("black", 8, 10);
        this.shapes[6] = new Triangle("purple", 11, 17);
        this.shapes[7] = new Circle("yellow", 15);
        this.shapes[8] = new Circle("orange", 9);
        this.shapes[9] = new Circle("gray", 6);
    }

    public Shape[] getShapes() {
            return this.shapes;
    }
    public double calculateTotalArea() {

        double totalArea = 0;

        for (Shape shape: shapes
             ) {
           totalArea += shape.calcArea();
        }

        return totalArea;
    }
    public double calculateTotalAreaByType(Class<? extends Shape> type) {
        double totalArea = 0;

        for (Shape shape : shapes) {
            if (type.isInstance(shape)) {
                totalArea += shape.calcArea();
            }
        }
        return totalArea;
    }
    public void sortByArea() {
        Arrays.sort(shapes, Comparator.comparingDouble(Shape::calcArea));
    }
    public void sortByColor() {
        Arrays.sort(shapes,
                Comparator.comparing(Shape::getShapeColor));
    }
}
