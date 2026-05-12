package hk.edu.polyu.comp.comp2021.clevis.model;

import java.util.Arrays;
import java.util.List;

public class Square extends Shape {
    private double x, y, sideLength;

    public Square(String name, double x, double y, double sideLength) {
        super(name);
        this.x = x;
        this.y = y;
        this.sideLength = sideLength;
    }

    @Override
    public void move(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public double[] getBoundingBox() {
        return new double[]{x, y, sideLength, sideLength};
    }

    @Override
    public boolean containsPoint(double px, double py) {
        double distanceToLeft = Math.abs(px - x);
        double distanceToRight = Math.abs(px - (x + sideLength));
        double distanceToTop = Math.abs(py - y);
        double distanceToBottom = Math.abs(py - (y + sideLength));

        boolean insideX = px >= x && px <= x + sideLength;
        boolean insideY = py >= y && py <= y + sideLength;

        if (insideX && insideY) {
            double minDist = Math.min(Math.min(distanceToLeft, distanceToRight),
                    Math.min(distanceToTop, distanceToBottom));
            return minDist < 0.05;
        } else if (insideX) {
            return Math.min(distanceToTop, distanceToBottom) < 0.05;
        } else if (insideY) {
            return Math.min(distanceToLeft, distanceToRight) < 0.05;
        } else {
            double dx = Math.max(Math.abs(px - (x + sideLength/2)) - sideLength/2, 0);
            double dy = Math.max(Math.abs(py - (y + sideLength/2)) - sideLength/2, 0);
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
        return String.format("Square[name=%s, x=%.2f, y=%.2f, side=%.2f]",
                getName(), x, y, sideLength);
    }

    @Override
    public List<String> getInfo() {
        return Arrays.asList(
                "Type: Square",
                "Name: " + getName(),
                String.format("Top-left: (%.2f, %.2f)", x, y),
                String.format("Side length: %.2f", sideLength)
        );
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getSideLength() { return sideLength; }
}
