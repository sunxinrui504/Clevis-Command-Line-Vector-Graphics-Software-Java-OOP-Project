import hk.edu.polyu.comp.comp2021.clevis.model.Circle;
import hk.edu.polyu.comp.comp2021.clevis.model.Group;
import hk.edu.polyu.comp.comp2021.clevis.model.Rectangle;
import hk.edu.polyu.comp.comp2021.clevis.model.Shape;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GroupTest {
    @Test
    void moveGroup(){
        List<Shape> children=List.of(
                new Rectangle("r",0,0,10,10),
                new Circle("c",5,5,2)
        );
        Group g=new Group("g",children);
        g.move(3,4);
        assertEquals(3,((Rectangle) children.get(0)).getX(),0.001);
        assertEquals(4, ((Rectangle) children.get(0)).getY(),0.001);
        assertEquals(8, ((Circle) children.get(1)).getCenterX(), 0.001);
        assertEquals(9, ((Circle)children.get(1)).getCenterY(), 0.001);
    }

    @Test
    void bboxGroup(){
        List<Shape> children=List.of(
                new Rectangle("r1",0,0,10,10),
                new Rectangle("r2",5,5,10,10)
        );
        Group g=new Group("g",children);
        double[] b=g.getBoundingBox();
        assertArrayEquals(new double[]{0,0,15,15},b,0.001);
    }
    @Test
    void emptyGroupBbox(){
        Group g = new Group("g",List.of());
        double[] b= g.getBoundingBox();
        assertArrayEquals(new double[]{0, 0, 0, 0}, b, 0.001);
    }

    @Test
    void emptyBbox() {
        Group g = new Group("g", List.of());
        double[] b = g.getBoundingBox();
        assertArrayEquals(new double[]{0, 0, 0, 0}, b, 0.001);
    }

    @Test
    void singleChildBboxAfterMove() {
        Rectangle r = new Rectangle("r", 0, 0, 5, 5);
        Group g = new Group("g", List.of(r));
        g.move(10, 20);
        double[] b = g.getBoundingBox();
        assertArrayEquals(new double[]{10, 20, 5, 5}, b, 0.001);
    }



    @Test
    void testIntersects(){
        Rectangle r1=new Rectangle("r1",0,0,10,10);
        Rectangle r2=new Rectangle("r2",5,5,10,10);
        Group g=new Group("g",List.of(r1));
        assertTrue(g.intersects(r2));
        assertTrue(r2.intersects(g));
    }

    @Test
    void testGetInfo(){
        Rectangle r=new Rectangle("r",0,0,1,1);
        Group g=new Group("g",List.of(r));
        List<String> info=g.getInfo();
        assertEquals(4,info.size());
        assertTrue(info.get(0).contains("Group"));
        assertTrue(info.get(3).contains("r (Rectangle)"));
    }

    @Test
    void toStringCovered() {
        Group g = new Group("gg", List.of(new Rectangle("r", 0, 0, 1, 1)));
        String s = g.toString();
        assertTrue(s.contains("gg") && s.contains("1 children"));
    }

    @Test
    void getChildrenDefensiveCopy(){
        List<Shape> children=new ArrayList<>();
        children.add(new Rectangle("r", 0,0,1,1));
        Group g=new Group("g",children);
        children.clear();
        assertEquals(1, g.getChildren().size());
    }

    @Test
    void intersectsWithNonOverlappingGroup(){
        Group g1=new Group("g1", List.of(new Rectangle("r1",0,0,1,1)));
        Group g2=new Group("g2", List.of(new Rectangle("r2",10,10,1,1)));
        assertFalse(g1.intersects(g2));
    }
}