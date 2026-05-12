package hk.edu.polyu.comp.comp2021.clevis.model;

import java.util.*;

public class ShapeManager {
    private final Map<String, Shape> shapes = new HashMap<>();
    private final List<Shape> creationOrder = new ArrayList<>();

    public boolean addShape(Shape shape) {
        if (shapes.containsKey(shape.getName())) {
            return false;
        }
        shapes.put(shape.getName(), shape);
        creationOrder.add(shape);
        return true;
    }

    public Shape getShape(String name) {
        return shapes.get(name);
    }

    public boolean removeShape(String name) {
        Shape shape = shapes.remove(name);
        if (shape != null) {
            creationOrder.remove(shape);
            if (shape instanceof Group) {
                Group group = (Group) shape;
                for (Shape child : group.getChildren()) {
                    removeShape(child.getName());
                }
            }
            return true;
        }
        return false;
    }

    public List<Shape> getAllShapes() {
        return new ArrayList<>(creationOrder);
    }

    public Shape findShapeAtPoint(double x, double y) {
        List<Shape> sortedShapes = new ArrayList<>(creationOrder);
        sortedShapes.sort((s1, s2) -> Integer.compare(s2.getZIndex(), s1.getZIndex()));

        for (Shape shape : sortedShapes) {
            if (shape.containsPoint(x, y)) {
                return shape;
            }
        }
        return null;
    }

    public boolean containsShape(String name) {
        return shapes.containsKey(name);
    }

    public void listAllShapes() {
        List<Shape> sortedShapes = new ArrayList<>(creationOrder);
        sortedShapes.sort((s1, s2) -> Integer.compare(s2.getZIndex(), s1.getZIndex()));

        if (sortedShapes.isEmpty()) {
            System.out.println("No shapes found.");
            return;
        }

        System.out.println("=== All Shapes (in Z-order, highest first) ===");
        for (Shape shape : sortedShapes) {
            System.out.println(shape);
        }
    }

    public boolean createGroup(String groupName, List<String> childNames) {
        if (shapes.containsKey(groupName)) {
            return false;
        }

        List<Shape> children = new ArrayList<>();
        for (String childName : childNames) {
            Shape child = shapes.get(childName);
            if (child == null) {
                return false;
            }
            children.add(child);
        }

        Group group = new Group(groupName, children);
        return addShape(group);
    }

    public boolean ungroup(String groupName) {
        Shape shape = shapes.get(groupName);
        if (!(shape instanceof Group)) {
            return false;
        }

        Group group = (Group) shape;
        for (Shape child : group.getChildren()) {
            // 重新添加子形状到管理器
            shapes.put(child.getName(), child);
            if (!creationOrder.contains(child)) {
                creationOrder.add(child);
            }
        }

        // 移除组
        shapes.remove(groupName);
        creationOrder.remove(group);
        return true;
    }

    public boolean checkIntersection(String name1, String name2) {
        Shape shape1 = shapes.get(name1);
        Shape shape2 = shapes.get(name2);
        if (shape1 == null || shape2 == null) {
            return false;
        }
        return shape1.intersects(shape2);
    }
}
