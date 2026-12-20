package org.example.model;

public class Rectangle extends Shape {

    protected double length;
    protected double width;

    public Rectangle(String shapeColor, double length, double width) {
        super(shapeColor);
        this.length = length;
        this.width = width;
    }

    @Override
    public String toString() {
        return super.toString() + " Length: " + this.length + " Width: " + this.width;
    }

    @Override
    public double calcArea() {
        return this.length * this.width;
    }
}
