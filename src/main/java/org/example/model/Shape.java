package org.example.model;

public abstract class Shape implements Drawable {
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    @Override
    public String toString() {
        String shapeName = this.getClass().getSimpleName();
        String color = this.getShapeColor();
        double area = this.calcArea();
        return "Name: " + shapeName + " Color: " + color + " Area: " + area;
    }

    @Override
    public void draw() {
        System.out.println(this);
    }

    public abstract double calcArea();

    public String getShapeColor() {
        return shapeColor;
    }

    public void setShapeColor(String shapeColor) {
        this.shapeColor = shapeColor;
    }
}
