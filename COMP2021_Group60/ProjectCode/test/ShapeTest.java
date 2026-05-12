import hk.edu.polyu.comp.comp2021.clevis.model.Circle;
import hk.edu.polyu.comp.comp2021.clevis.model.Rectangle;
import hk.edu.polyu.comp.comp2021.clevis.model.Shape;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShapeTest {
    @Test
    void zIndexIncreases(){
        Shape a=new Rectangle("a",0,0,1,1);
        Shape b=new Circle("b",0,0,1);
        assertTrue(b.getZIndex()>a.getZIndex());
    }
}