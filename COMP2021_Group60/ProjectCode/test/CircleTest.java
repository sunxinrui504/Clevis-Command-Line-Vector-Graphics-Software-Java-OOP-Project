import hk.edu.polyu.comp.comp2021.clevis.model.Circle;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CircleTest {
    @Test
    void createAndMove() {
        Circle c=new Circle("c",5,5,2.5);
        assertEquals(2.5,c.getRadius(),0.001);
        c.move(1, 1);
        assertEquals(6,c.getCenterX(),0.001);
        assertEquals(6,c.getCenterY(),0.001);
    }

    @Test
    void bbox() {
        Circle c=new Circle("c",0,0,3);
        double[] b=c.getBoundingBox();
        assertArrayEquals(new double[]{-3, -3, 6, 6}, b,0.001);
    }

    @Test
    void containsPointOutline() {
        Circle c=new Circle("c", 0, 0, 5);
        assertTrue(c.containsPoint(5.04,0));
        assertFalse(c.containsPoint(5.06,0));
    }

    @Test
    void toStringCovered() {
        Circle c = new Circle("c", 1, 2, 3);
        String s =c.toString();
        assertTrue(s.contains("Circle") && s.contains("3"));
    }
    @Test
    void rightEdge() {
        Circle c = new Circle("c", 0, 0, 5);
        assertTrue(c.containsPoint(5.04, 0));
        assertFalse(c.containsPoint(5.06, 0));
    }


    @Test
    void bottomEdge() {
        Circle c = new Circle("c", 0, 0, 5);
        assertTrue(c.containsPoint(0, 5.04));
        assertFalse(c.containsPoint(0, 5.06));
    }

    @Test
    void insideButNotOutline() {
        Circle c = new Circle("c", 0, 0, 5);
        assertFalse(c.containsPoint(0, 0));
    }
    @Test
    void testContainsPointOnCircleEdge(){
        Circle c=new Circle("c", 0, 0, 5);
        assertTrue(c.containsPoint(5, 0));
        assertTrue(c.containsPoint(-5, 0));
        assertTrue(c.containsPoint(0, -5));
    }

    @Test
    void testContainsPointOutsideCircle(){
        Circle c=new Circle("c", 0, 0, 5);
        assertFalse(c.containsPoint(5.1, 0));
        assertFalse(c.containsPoint(0, 5.1));
    }

    @Test
    void testIntersects() {
        Circle c1 = new Circle("c1", 0, 0, 5);
        Circle c2 = new Circle("c2", 7, 0, 3);
        assertTrue(c1.intersects(c2));
        Circle c3 = new Circle("c3", 20, 20, 2);
        assertFalse(c1.intersects(c3));
    }

    @Test
    void testGetInfo() {
        Circle c = new Circle("c", 1, 2, 3);
        List<String> info = c.getInfo();
        assertEquals(4, info.size());
        assertTrue(info.get(0).contains("Circle"));
        assertTrue(info.get(2).contains("Center: (1.00, 2.00)"));
    }

}