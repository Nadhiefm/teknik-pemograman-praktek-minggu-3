public class Circle extends Shape {
    private double radius;

    // No-arg constructor
    public Circle() {
        super();
        this.radius = 1.0;
    }

    // Constructor with radius
    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    // Constructor with radius, color, and filled
    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Get area of circle
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Get perimeter of circle
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    // toString method
    @Override
    public String toString() {
        return "A Circle with radius=" + radius + ", which is a subclass of " + super.toString();
    }
}
