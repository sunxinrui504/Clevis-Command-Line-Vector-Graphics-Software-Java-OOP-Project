package hk.edu.polyu.comp.comp2021.clevis.model;

import java.util.ArrayList;
import java.util.List;

public class Group extends Shape {
    private List<Shape> children;

    public Group(String name, List<Shape> children) {
        super(name);
        this.children = new ArrayList<>(children);
    }

    @Override
    public void move(double dx, double dy) {
        for (Shape child : children) {
            child.move(dx, dy);
        }
    }

    @Override
    public double[] getBoundingBox() {
        if (children.isEmpty()) {
            return new double[]{0, 0, 0, 0};
        }

        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxX = Double.MIN_VALUE;
        double maxY = Double.MIN_VALUE;

        for (Shape child : children) {
            double[] bbox = child.getBoundingBox();
            minX = Math.min(minX, bbox[0]);
            minY = Math.min(minY, bbox[1]);
            maxX = Math.max(maxX, bbox[0] + bbox[2]);
            maxY = Math.max(maxY, bbox[1] + bbox[3]);
        }

        return new double[]{minX, minY, maxX - minX, maxY - minY};
    }

    @Override
    public boolean containsPoint(double x, double y) {
        for (Shape child : children) {
            if (child.containsPoint(x, y)) {
                return true;
            }
        }
        return false;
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
        return String.format("Group[name=%s, %d children]", getName(), children.size());
    }

    @Override
    public List<String> getInfo() {
        List<String> info = new ArrayList<>();
        info.add("Type: Group");
        info.add("Name: " + getName());
        info.add("Children: " + children.size());
        for (Shape child : children) {
            info.add("  - " + child.getName() + " (" + child.getClass().getSimpleName() + ")");
        }
        return info;
    }

    public List<Shape> getChildren() {
        return new ArrayList<>(children);
    }

    public void ungroup() {
        // 解组逻辑在ShapeManager中处理
    }
}
