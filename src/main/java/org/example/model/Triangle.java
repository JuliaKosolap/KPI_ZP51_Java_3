package org.example.model;

public class Triangle extends Shape {
    protected double length;
    protected double height;

    public Triangle(String shapeColor, double length, double height) {
        super(shapeColor);
        this.length = length;
        this.height = height;
    }

    @Override
    public String toString() {
        return super.toString() + " Length: " + this.length + " Height: " + this.height;
    }

    @Override
    public double calcArea() {
        return length * height / 2;
    }




}
