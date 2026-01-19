package workshop11;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Main {
    public static void main(String[] args) {

        // Array of Shape objects
        Shape[] shapes = new Shape[2];

        shapes[0] = new Rectangle(5, 3);
        shapes[1] = new Circle(4);

        // Loop through shapes
        for (Shape s : shapes) {
            s.displayShapeInfo();

            // Casting to Drawable to call draw()
            Drawable d = (Drawable) s;
            d.draw();

            
        }
    }
}

