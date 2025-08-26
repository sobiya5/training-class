package core;

public class Sealed {
// Sealed base class Shape
    public sealed static class Shape permits Rectangle {
        // Base class for shapes (currently only Rectangle allowed)
    }

    // Only permitted subclass: Rectangle
    public final static class Rectangle extends Shape {
        private double width;
        private double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        public double area() {
            return width * height;
        }

        public double perimeter() {
            return 2 * (width + height);
        }

        @Override
        public String toString() {
            return "Rectangle [width=" + width + ", height=" + height + "]";
        }
    }

    // Main method
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5.0, 10.0);
        System.out.println(rect);
        System.out.println("Area: " + rect.area());
        System.out.println("Perimeter: " + rect.perimeter());
    }
}
