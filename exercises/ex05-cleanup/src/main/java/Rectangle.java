/**
 * Represents a rectangle with a given width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a Rectangle with the specified width and height.
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Computes and returns the area of this rectangle.
     *
     * @return the area (width times height)
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     *
     * @param factor the factor by which to scale width and height
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Compares this rectangle's area with another rectangle's area.
     *
     * @param other the other rectangle to compare against
     * @return true if this rectangle has a strictly larger area than {@code other}
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
