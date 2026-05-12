package hk.edu.polyu.comp.comp2021.clevis.application;

import hk.edu.polyu.comp.comp2021.clevis.model.*;
import hk.edu.polyu.comp.comp2021.clevis.util.Logger;

import java.util.*;

public class Main {
    private static ShapeManager shapeManager = new ShapeManager();
    private static Logger logger;

    public static void main(String[] args) {
        // 处理命令行参数
        String htmlFile = "log.html";
        String txtFile = "log.txt";

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-html") && i + 1 < args.length) {
                htmlFile = args[i + 1];
            } else if (args[i].equals("-txt") && i + 1 < args.length) {
                txtFile = args[i + 1];
            }
        }

        logger = new Logger(htmlFile, txtFile);

        System.out.println("=== Clevis - Command Line Vector Graphics Software ===");
        System.out.println("Group 60");
        System.out.println("Type 'help' for available commands");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("clevis> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            // 记录命令到日志
            logger.logCommand(input);

            String[] tokens = input.split("\\s+");
            String command = tokens[0].toLowerCase();

            try {
                switch (command) {
                    case "rectangle":
                        handleRectangle(tokens);
                        break;
                    case "circle":
                        handleCircle(tokens);
                        break;
                    case "line":
                        handleLine(tokens);
                        break;
                    case "square":
                        handleSquare(tokens);
                        break;
                    case "group":
                        handleGroup(tokens);
                        break;
                    case "ungroup":
                        handleUngroup(tokens);
                        break;
                    case "move":
                        handleMove(tokens);
                        break;
                    case "delete":
                        handleDelete(tokens);
                        break;
                    case "boundingbox":
                        handleBoundingBox(tokens);
                        break;
                    case "shapeat":
                        handleShapeAt(tokens);
                        break;
                    case "intersect":
                        handleIntersect(tokens);
                        break;
                    case "list":
                        handleList(tokens);
                        break;
                    case "listall":
                        handleListAll();
                        break;
                    case "help":
                        showHelp();
                        break;
                    case "quit":
                        System.out.println("Exiting Clevis. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Unknown command: " + command);
                        System.out.println("Type 'help' for available commands");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void handleRectangle(String[] tokens) {
        if (tokens.length != 6) {
            System.out.println("Usage: rectangle <name> <x> <y> <width> <height>");
            return;
        }

        String name = tokens[1];
        double x = Double.parseDouble(tokens[2]);
        double y = Double.parseDouble(tokens[3]);
        double width = Double.parseDouble(tokens[4]);
        double height = Double.parseDouble(tokens[5]);

        if (shapeManager.containsShape(name)) {
            System.out.println("Error: Shape name '" + name + "' already exists");
            return;
        }

        Rectangle rect = new Rectangle(name, x, y, width, height);
        if (shapeManager.addShape(rect)) {
            System.out.println("Rectangle '" + name + "' created successfully");
        } else {
            System.out.println("Failed to create rectangle");
        }
    }

    private static void handleCircle(String[] tokens) {
        if (tokens.length != 5) {
            System.out.println("Usage: circle <name> <centerX> <centerY> <radius>");
            return;
        }

        String name = tokens[1];
        double centerX = Double.parseDouble(tokens[2]);
        double centerY = Double.parseDouble(tokens[3]);
        double radius = Double.parseDouble(tokens[4]);

        if (shapeManager.containsShape(name)) {
            System.out.println("Error: Shape name '" + name + "' already exists");
            return;
        }

        Circle circle = new Circle(name, centerX, centerY, radius);
        if (shapeManager.addShape(circle)) {
            System.out.println("Circle '" + name + "' created successfully");
        } else {
            System.out.println("Failed to create circle");
        }
    }

    private static void handleLine(String[] tokens) {
        if (tokens.length != 6) {
            System.out.println("Usage: line <name> <x1> <y1> <x2> <y2>");
            return;
        }

        String name = tokens[1];
        double x1 = Double.parseDouble(tokens[2]);
        double y1 = Double.parseDouble(tokens[3]);
        double x2 = Double.parseDouble(tokens[4]);
        double y2 = Double.parseDouble(tokens[5]);

        if (shapeManager.containsShape(name)) {
            System.out.println("Error: Shape name '" + name + "' already exists");
            return;
        }

        Line line = new Line(name, x1, y1, x2, y2);
        if (shapeManager.addShape(line)) {
            System.out.println("Line '" + name + "' created successfully");
        } else {
            System.out.println("Failed to create line");
        }
    }

    private static void handleSquare(String[] tokens) {
        if (tokens.length != 5) {
            System.out.println("Usage: square <name> <x> <y> <sideLength>");
            return;
        }

        String name = tokens[1];
        double x = Double.parseDouble(tokens[2]);
        double y = Double.parseDouble(tokens[3]);
        double sideLength = Double.parseDouble(tokens[4]);

        if (shapeManager.containsShape(name)) {
            System.out.println("Error: Shape name '" + name + "' already exists");
            return;
        }

        Square square = new Square(name, x, y, sideLength);
        if (shapeManager.addShape(square)) {
            System.out.println("Square '" + name + "' created successfully");
        } else {
            System.out.println("Failed to create square");
        }
    }

    private static void handleGroup(String[] tokens) {
        if (tokens.length < 3) {
            System.out.println("Usage: group <groupName> <shapeName1> <shapeName2> ...");
            return;
        }

        String groupName = tokens[1];
        List<String> childNames = new ArrayList<>();
        for (int i = 2; i < tokens.length; i++) {
            childNames.add(tokens[i]);
        }

        if (shapeManager.createGroup(groupName, childNames)) {
            System.out.println("Group '" + groupName + "' created successfully with " + childNames.size() + " shapes");
        } else {
            System.out.println("Failed to create group");
        }
    }

    private static void handleUngroup(String[] tokens) {
        if (tokens.length != 2) {
            System.out.println("Usage: ungroup <groupName>");
            return;
        }

        String groupName = tokens[1];
        if (shapeManager.ungroup(groupName)) {
            System.out.println("Group '" + groupName + "' ungrouped successfully");
        } else {
            System.out.println("Failed to ungroup '" + groupName + "' (not found or not a group)");
        }
    }

    private static void handleMove(String[] tokens) {
        if (tokens.length != 4) {
            System.out.println("Usage: move <name> <dx> <dy>");
            return;
        }

        String name = tokens[1];
        double dx = Double.parseDouble(tokens[2]);
        double dy = Double.parseDouble(tokens[3]);

        Shape shape = shapeManager.getShape(name);
        if (shape == null) {
            System.out.println("Error: Shape '" + name + "' not found");
            return;
        }

        shape.move(dx, dy);
        System.out.println("Moved shape '" + name + "' by (" + dx + ", " + dy + ")");
    }

    private static void handleDelete(String[] tokens) {
        if (tokens.length != 2) {
            System.out.println("Usage: delete <name>");
            return;
        }

        String name = tokens[1];
        if (shapeManager.removeShape(name)) {
            System.out.println("Shape '" + name + "' deleted successfully");
        } else {
            System.out.println("Error: Shape '" + name + "' not found");
        }
    }

    private static void handleBoundingBox(String[] tokens) {
        if (tokens.length != 2) {
            System.out.println("Usage: boundingbox <name>");
            return;
        }

        String name = tokens[1];
        Shape shape = shapeManager.getShape(name);
        if (shape == null) {
            System.out.println("Error: Shape '" + name + "' not found");
            return;
        }

        double[] bbox = shape.getBoundingBox();
        System.out.printf("Bounding box of '%s': (%.2f, %.2f, %.2f, %.2f)%n",
                name, bbox[0], bbox[1], bbox[2], bbox[3]);
    }

    private static void handleShapeAt(String[] tokens) {
        if (tokens.length != 3) {
            System.out.println("Usage: shapeAt <x> <y>");
            return;
        }

        double x = Double.parseDouble(tokens[1]);
        double y = Double.parseDouble(tokens[2]);

        Shape shape = shapeManager.findShapeAtPoint(x, y);
        if (shape != null) {
            System.out.println("Topmost shape at (" + x + ", " + y + "): " + shape.getName());
        } else {
            System.out.println("No shape found at (" + x + ", " + y + ")");
        }
    }

    private static void handleIntersect(String[] tokens) {
        if (tokens.length != 3) {
            System.out.println("Usage: intersect <name1> <name2>");
            return;
        }

        String name1 = tokens[1];
        String name2 = tokens[2];

        boolean intersects = shapeManager.checkIntersection(name1, name2);
        if (intersects) {
            System.out.println("Shapes '" + name1 + "' and '" + name2 + "' intersect");
        } else {
            System.out.println("Shapes '" + name1 + "' and '" + name2 + "' do not intersect");
        }
    }

    private static void handleList(String[] tokens) {
        if (tokens.length != 2) {
            System.out.println("Usage: list <name>");
            return;
        }

        String name = tokens[1];
        Shape shape = shapeManager.getShape(name);
        if (shape == null) {
            System.out.println("Error: Shape '" + name + "' not found");
            return;
        }

        System.out.println("=== Shape Information ===");
        for (String info : shape.getInfo()) {
            System.out.println(info);
        }
    }

    private static void handleListAll() {
        shapeManager.listAllShapes();
    }

    private static void showHelp() {
        System.out.println("=== Available Commands ===");
        System.out.println("rectangle <name> <x> <y> <width> <height> - Create rectangle");
        System.out.println("circle <name> <centerX> <centerY> <radius> - Create circle");
        System.out.println("line <name> <x1> <y1> <x2> <y2> - Create line");
        System.out.println("square <name> <x> <y> <sideLength> - Create square");
        System.out.println("group <groupName> <shape1> <shape2> ... - Group shapes");
        System.out.println("ungroup <groupName> - Ungroup shapes");
        System.out.println("move <name> <dx> <dy> - Move shape");
        System.out.println("delete <name> - Delete shape");
        System.out.println("boundingbox <name> - Show bounding box");
        System.out.println("shapeAt <x> <y> - Find topmost shape at point");
        System.out.println("intersect <name1> <name2> - Check if shapes intersect");
        System.out.println("list <name> - Show shape details");
        System.out.println("listall - List all shapes");
        System.out.println("help - Show this help");
        System.out.println("quit - Exit program");
        System.out.println("\nLog files: log.html, log.txt");
    }
}

/*
clevis> rectangle r1 0 0 10 10
Rectangle 'r1' created successfully

clevis> circle c1 5 5 3
Circle 'c1' created successfully

clevis> square s1 2 2 4
Square 's1' created successfully

clevis> line l1 0 0 10 10
Line 'l1' created successfully

clevis> group g1 r1 c1 s1
Group 'g1' created successfully with 3 shapes

clevis> move g1 5 5
Moved shape 'g1' by (5.0, 5.0)

clevis> boundingbox g1
Bounding box of 'g1': (5.00, 5.00, 10.00, 10.00)

clevis> shapeAt 7 7
Topmost shape at (7.0, 7.0): g1

clevis> intersect r1 c1
Shapes 'r1' and 'c1' intersect

clevis> list c1
=== Shape Information ===
Type: Circle
Name: c1
Center: (10.00, 10.00)
Radius: 3.00

clevis> listall
=== All Shapes (in Z-order, highest first) ===
Group[name=g1, 3 children]
Line[name=l1, from=(0.00, 0.00), to=(10.00, 10.00)]
Square[name=s1, x=7.00, y=7.00, side=4.00]
Circle[name=c1, center=(10.00, 10.00), radius=3.00]
Rectangle[name=r1, x=5.00, y=5.00, width=10.00, height=10.00]

clevis> ungroup g1
Group 'g1' ungrouped successfully

clevis> delete l1
Shape 'l1' deleted successfully

clevis> shapeAt 10 10
No shape found at (10.0, 10.0)

clevis> listall
=== All Shapes (in Z-order, highest first) ===
Square[name=s1, x=7.00, y=7.00, side=4.00]
Circle[name=c1, center=(10.00, 10.00), radius=3.00]
Rectangle[name=r1, x=5.00, y=5.00, width=10.00, height=10.00]

clevis> help
=== Available Commands ===
rectangle <name> <x> <y> <width> <height> - Create rectangle
circle <name> <centerX> <centerY> <radius> - Create circle
line <name> <x1> <y1> <x2> <y2> - Create line
square <name> <x> <y> <sideLength> - Create square
group <groupName> <shape1> <shape2> ... - Group shapes
ungroup <groupName> - Ungroup shapes
move <name> <dx> <dy> - Move shape
delete <name> - Delete shape
boundingbox <name> - Show bounding box
shapeAt <x> <y> - Find topmost shape at point
intersect <name1> <name2> - Check if shapes intersect
list <name> - Show shape details
listall - List all shapes
help - Show this help
quit - Exit program

Log files: log.html, log.txt

clevis> quit
Exiting Clevis. Goodbye!
*/
