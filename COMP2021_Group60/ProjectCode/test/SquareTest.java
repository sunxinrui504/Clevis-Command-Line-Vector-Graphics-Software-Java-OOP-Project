import hk.edu.polyu.comp.comp2021.clevis.model.Rectangle;
import hk.edu.polyu.comp.comp2021.clevis.model.Square;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SquareTest {
    @Test
    void createAndMove(){
        Square s=new Square("s",1,2,3);
        assertEquals(3, s.getSideLength(),0.001);
        s.move(4, 5);
        assertEquals(5, s.getX(),0.001);
        assertEquals(7, s.getY(),0.001);
    }

    @Test
    void bbox(){
        Square s=new Square("s", 10, 20, 5);
        assertArrayEquals(new double[]{10, 20, 5, 5}, s.getBoundingBox(),0.001);
    }
    @Test
    void containsPointOnRightEdge(){
        Square s=new Square("s",0,0,10);
        assertTrue(s.containsPoint(10.04,5));
        assertFalse(s.containsPoint(10.06,5));
    }

    @Test
    void hitTopLeftEdge(){
        Square s=new Square("s", 10, 20, 5);
        assertTrue(s.containsPoint(10.04,20));
        assertFalse(s.containsPoint(9.94, 20));
    }

    @Test
    void hitBottomRightEdge() {
        Square s = new Square("s", 0, 0, 10);
        assertTrue(s.containsPoint(10, 10.04));
        assertFalse(s.containsPoint(10, 10.06));
    }

    @Test
    void insideButNotOnEdge() {
        Square s = new Square("s", 0, 0, 10);
        assertFalse(s.containsPoint(5, 5));
    }

    @Test
    void toStringCovered(){
        Square s=new Square("sq", 1, 2, 3);
        String str=s.toString();
        assertTrue(str.contains("sq"));
    }

    @Test
    void testContainsPointOnAllEdges(){
        Square s=new Square("s", 0, 0, 10);
        assertTrue(s.containsPoint(0.04, 5));
        assertTrue(s.containsPoint(9.96, 5));
        assertTrue(s.containsPoint(5, 0.04));
        assertTrue(s.containsPoint(5, 9.96));
        assertFalse(s.containsPoint(5, 5));
    }

    @Test
    void testIntersects(){
        Square s=new Square("s", 0, 0, 10);
        Rectangle r=new Rectangle("r",5, 5,10, 10);
        assertTrue(s.intersects(r));
    }

    @Test
    void testGetInfo() {
        Square s=new Square("s",1,2,3);
        List<String> info = s.getInfo();
        assertEquals(4, info.size());
        assertTrue(info.get(3).contains("Side length: 3.00"));
    }
}
