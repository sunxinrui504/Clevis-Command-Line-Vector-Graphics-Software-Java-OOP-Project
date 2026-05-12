package hk.edu.polyu.comp.comp2021.clevis.model;

import java.util.Arrays;
import java.util.List;

public class Circle extends Shape {
    private double centerX, centerY, radius;

    public Circle(String name, double centerX, double centerY, double radius) {
        super(name);
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }

    @Override
    public void move(double dx, double dy) {
        this.centerX += dx;
        this.centerY += dy;
    }

    @Override
    public double[] getBoundingBox() {
        return new double[]{centerX - radius, centerY - radius, radius * 2, radius * 2};
    }

    @Override
    public boolean containsPoint(double px, double py) {
        double distanceToCenter = Math.sqrt(Math.pow(px - centerX, 2) + Math.pow(py - centerY, 2));
        return Math.abs(distanceToCenter - radius) < 0.05;
    }

    @Override
    public boolean intersects(Shape other) {
        double[] thisBox = this.getBoundingBox();
        double[] otherBox = other.getBoundingBox();
        return thisBox[0] < otherBox[0] + otherBox[2] &&
                thisBox[0] + thisBox[2] > otherBox[0] &&
                thisBox[1] < otherBox[1] + otherBox[3] &&
                thisBox[1] + thisBox[3] > otherBox[1];
    }

    @Override
    public String toString() {
        return String.format("Circle[name=%s, center=(%.2f, %.2f), radius=%.2f]",
                getName(), centerX, centerY, radius);
    }

    @Override
    public List<String> getInfo() {
        return Arrays.asList(
                "Type: Circle",
                "Name: " + getName(),
                String.format("Center: (%.2f, %.2f)", centerX, centerY),
                String.format("Radius: %.2f", radius)
        );
    }

    public double getCenterX() { return centerX; }
    public double getCenterY() { return centerY; }
    public double getRadius() { return radius; }
}
