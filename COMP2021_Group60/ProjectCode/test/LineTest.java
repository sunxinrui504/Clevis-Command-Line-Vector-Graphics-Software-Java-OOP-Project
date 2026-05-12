import hk.edu.polyu.comp.comp2021.clevis.model.Line;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LineTest {
    @Test
    void createAndMove(){
        Line l=new Line("l", 0,0,10,10);
        assertEquals(0,l.getX1(),0.001);
        assertEquals(10,l.getY2(),0.001);
        l.move(2, 3);
        assertEquals(2,l.getX1(),0.001);
        assertEquals(3,l.getY1(),0.001);
    }

    @Test
    void bbox() {
        Line l=new Line("l",1,2,4,6);
        assertArrayEquals(new double[]{1,2,3,4},l.getBoundingBox(),0.001);
    }
    @Test
    void degenerateToPoint(){
        Line l=new Line("l", 7,8,7, 8);
        assertTrue(l.containsPoint(7,8));
        assertFalse(l.containsPoint(7.1, 8));
    }

    @Test
    void boundingBox(){
        Line l=new Line("l", 1,2,4, 6);
        double[] b=l.getBoundingBox();
        assertArrayEquals(new double[]{1, 2, 3, 4}, b, 0.001);
    }

    @Test
    void horizontalEdge() {
        Line l =new Line("h", 0, 0,10,0);
        assertTrue(l.containsPoint(5,0.04));
        assertFalse(l.containsPoint(5,0.06));
    }

    @Test
    void verticalEdge() {
        Line l = new Line("v", 0, 0, 0, 10);
        assertTrue(l.containsPoint(0.04, 5));
        assertFalse(l.containsPoint(0.06, 5));
    }
    @Test
    void toStringCovered(){
        Line l = new Line("l", 0, 0, 1, 1);
        String s = l.toString();
        assertTrue(s.startsWith("Line"));
    }


    @Test
    void testContainsPointOnHorizontal() {
        Line l = new Line("l", 0, 0, 10, 0);
        assertTrue(l.containsPoint(5, 0.04));
        assertFalse(l.containsPoint(5, 0.06));
    }

    @Test
    void testIntersects() {
        Line l1 = new Line("l1", 0, 0, 10, 10);
        Line l2 = new Line("l2", 0, 10, 10, 0);
        assertTrue(l1.intersects(l2));
    }

    @Test
    void testGetInfo() {
        Line l = new Line("l", 1, 2, 3, 4);
        List<String> info = l.getInfo();
        assertEquals(4, info.size());
        assertTrue(info.get(2).contains("Start point: (1.00, 2.00)"));
    }
}