package org.example.model;

public class Circle extends Shape{

    protected double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public String toString() {
        return super.toString() + " Radius: " + radius;
    }
    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }
}
