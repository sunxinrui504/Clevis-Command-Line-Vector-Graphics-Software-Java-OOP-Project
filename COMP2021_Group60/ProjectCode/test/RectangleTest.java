import hk.edu.polyu.comp.comp2021.clevis.model.Rectangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {
    @Test
    void createAndMove(){
        Rectangle r=new Rectangle("r",0,0,10,5);
        assertEquals("r",r.getName());
        assertEquals(10,r.getWidth(),0.001);
        r.move(3, 4);
        assertEquals(3,r.getX(),0.001);
        assertEquals(4,r.getY(),0.001);
    }

    @Test
    void bbox(){
        Rectangle r=new Rectangle("r",2,3,4,5);
        double[] b=r.getBoundingBox();
        assertArrayEquals(new double[]{2, 3, 4, 5}, b,0.001);
    }

    @Test
    void containsPointOutline(){
        Rectangle r=new Rectangle("r",0,0,10,10);
        assertTrue(r.containsPoint(0.04, 5));
        assertFalse(r.containsPoint(0.06, 5));
    }
    @Test
    void containsPointCornersAndEdges() {
        Rectangle r = new Rectangle("r", 0, 0, 10, 10);
        assertTrue(r.containsPoint(0.04, 0));
        assertTrue(r.containsPoint(9.96, 5));
        assertTrue(r.containsPoint(5, 0.04));
        assertTrue(r.containsPoint(5, 9.96));
        assertFalse(r.containsPoint(10.1, 5));
    }

    @Test
    void intersectsWithOtherRectangle() {
        Rectangle r1 = new Rectangle("r1", 0, 0, 10, 10);
        Rectangle r2 = new Rectangle("r2", 5, 5, 10, 10);
        assertTrue(r1.intersects(r2));
    }

    @Test
    void getInfoFormat() {
        Rectangle r = new Rectangle("r", 1, 2, 3, 4);
        assertTrue(r.getInfo().get(2).contains("Top-left: (1.00, 2.00)"));
    }

    @Test
    void testToString() {
        Rectangle r = new Rectangle("r", 0, 0, 1, 1);
        assertTrue(r.toString().contains("Rectangle[name=r, x=0.00, y=0.00"));
    }
}