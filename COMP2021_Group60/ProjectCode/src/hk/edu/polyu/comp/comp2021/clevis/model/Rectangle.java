package hk.edu.polyu.comp.comp2021.clevis.model;

import java.util.Arrays;
import java.util.List;

public class Rectangle extends Shape {
    private double x, y, width, height;

    public Rectangle(String name, double x, double y, double width, double height) {
        super(name);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void move(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public double[] getBoundingBox() {
        return new double[]{x, y, width, height};
    }

    @Override
    public boolean containsPoint(double px, double py) {
        double distanceToLeft = Math.abs(px - x);
        double distanceToRight = Math.abs(px - (x + width));
        double distanceToTop = Math.abs(py - y);
        double distanceToBottom = Math.abs(py - (y + height));

        boolean insideX = px >= x && px <= x + width;
        boolean insideY = py >= y && py <= y + height;

        if (insideX && insideY) {
            double minDist = Math.min(Math.min(distanceToLeft, distanceToRight),
                    Math.min(distanceToTop, distanceToBottom));
            return minDist < 0.05;
        } else if (insideX) {
            return Math.min(distanceToTop, distanceToBottom) < 0.05;
        } else if (insideY) {
            return Math.min(distanceToLeft, distanceToRight) < 0.05;
        } else {
            double dx = Math.max(Math.abs(px - (x + width/2)) - width/2, 0);
            double dy = Math.max(Math.abs(py - (y + height/2)) - height/2, 0);
            return Math.sqrt(dx*dx + dy*dy) < 0.05;
        }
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
        return String.format("Rectangle[name=%s, x=%.2f, y=%.2f, width=%.2f, height=%.2f]",
                getName(), x, y, width, height);
    }

    @Override
    public List<String> getInfo() {
        return Arrays.asList(
                "Type: Rectangle",
                "Name: " + getName(),
                String.format("Top-left: (%.2f, %.2f)", x, y),
                String.format("Width: %.2f", width),
                String.format("Height: %.2f", height)
        );
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}