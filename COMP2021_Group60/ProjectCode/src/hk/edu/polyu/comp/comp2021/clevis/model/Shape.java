package hk.edu.polyu.comp.comp2021.clevis.model;

import java.util.List;

public abstract class Shape {
    private final String name;
    private static int nextZIndex = 0;
    private final int zIndex;

    public Shape(String name) {
        this.name = name;
        this.zIndex = nextZIndex++;
    }

    public String getName() { return name; }
    public int getZIndex() { return zIndex; }

    public abstract void move(double dx, double dy);
    public abstract double[] getBoundingBox();
    public abstract boolean containsPoint(double x, double y);
    public abstract boolean intersects(Shape other);
    public abstract String toString();
    public abstract List<String> getInfo();
}