package workshop11;


/**
 * Write a description of class Rectangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public class Rectangle extends Shape implements Drawable {

    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implement abstract methods
    
    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    // Implement interface method
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}
