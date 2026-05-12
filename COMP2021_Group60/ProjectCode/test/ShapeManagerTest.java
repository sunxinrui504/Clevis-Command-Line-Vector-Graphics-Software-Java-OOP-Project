import hk.edu.polyu.comp.comp2021.clevis.model.Circle;
import hk.edu.polyu.comp.comp2021.clevis.model.Rectangle;
import hk.edu.polyu.comp.comp2021.clevis.model.Shape;
import hk.edu.polyu.comp.comp2021.clevis.model.ShapeManager;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShapeManagerTest {
    private final ShapeManager mgr=new ShapeManager();

    @Test
    void addAndRemove(){
        assertTrue(mgr.addShape(new Rectangle("r",0,0,1,1)));
        assertFalse(mgr.addShape(new Rectangle("r",2,2,3,3)));
        assertTrue(mgr.removeShape("r"));
        assertNull(mgr.getShape("r"));
    }

    @Test
    void groupAndUngroup(){
        mgr.addShape(new Rectangle("r",0,0,10,10));
        mgr.addShape(new Circle("c",5,5,3));
        assertTrue(mgr.createGroup("g", List.of("r","c")));
        assertNotNull(mgr.getShape("g"));
        assertTrue(mgr.ungroup("g"));
        assertNull(mgr.getShape("g"));
        assertNotNull(mgr.getShape("r"));
    }

    @Test
    void intersect(){
        mgr.addShape(new Rectangle("a",0,0,10,10));
        mgr.addShape(new Rectangle("b",5,5,10,10));
        assertTrue(mgr.checkIntersection("a","b"));
    }

    @Test
    void shapeAt(){
        ShapeManager mgr=new ShapeManager();
        mgr.addShape(new Rectangle("r",0,0,10,10));
        Shape s=mgr.findShapeAtPoint(10.04,5);
        assertNotNull(s,"the right of the rectangle 0.04 should hit");
        assertEquals("r",s.getName());
    }

    @Test
    void listAll(){
        mgr.addShape(new Rectangle("a",0,0,1,1));
        mgr.addShape(new Rectangle("b",2,2,1,1));
        assertDoesNotThrow(() -> mgr.listAllShapes());
    }
    @Test
    void removeNonExist() {
        assertFalse(mgr.removeShape("none"));
    }

    @Test
    void intersectWithNull() {
        mgr.addShape(new Rectangle("a", 0,0,1,1));
        assertFalse(mgr.checkIntersection("a", "none"));
    }

    @Test
    void listAllEmpty() {
        assertDoesNotThrow(() -> mgr.listAllShapes());
    }

    @Test
    void shapeAtNoHit(){
        mgr.addShape(new Rectangle("r", 0, 0, 1, 1));
        assertNull(mgr.findShapeAtPoint(100, 100));
    }

    @Test
    void removeGroupAlsoRemovesChildren(){
        mgr.addShape(new Rectangle("r1", 0, 0, 1, 1));
        mgr.addShape(new Rectangle("r2", 2, 2, 1, 1));
        mgr.createGroup("g", List.of("r1", "r2"));
        mgr.removeShape("g");
        assertNull(mgr.getShape("r1"));
        assertNull(mgr.getShape("r2"));
    }

    @Test
    void ungroupRestoresChildrenInOrder(){
        mgr.addShape(new Rectangle("a", 0, 0, 1, 1));
        mgr.addShape(new Rectangle("b", 1, 1, 1, 1));
        mgr.createGroup("g", List.of("a", "b"));
        mgr.ungroup("g");
        assertNotNull(mgr.getShape("a"));
        assertNotNull(mgr.getShape("b"));
        assertTrue(mgr.getAllShapes().contains(mgr.getShape("a")));
    }

}
