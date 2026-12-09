/** A rectangle with a width and a height that can be scaled and compared by area. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width the width of this rectangle
   * @param height the height of this rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of this rectangle in place, so its area changes by the square of the
   * factor.
   *
   * @param factor the number to multiply the width and the height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a strictly greater area than another one.
   *
   * @param other the rectangle to compare with
   * @return true if and only if this rectangle's area is greater than the area of other
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
