/**
 * A class that represents a rectangle.
*/
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with width {@code w} and height {@code h}
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of the rectangle
     * @return area of the rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor scale the rectangle by {@code factor}
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Compares the areas of two rectangles.
     * @param other the other rectangle to compare to
     * @return true if this rectangle has a greater area than other
     */
    public boolean isLargerThan(Rectangle other){
        if (area() > other.area()) {
            return true;
        } else {
            return false;
        }
    }
}
