/**
 * The Cylinder class models a cylinder, which is a subclass of Circle.
 * It inherits radius and color from Circle, and adds height.
 */
public class Cylinder extends Circle { // Save as "Cylinder.java"
    private double height; // private variable

    // Constructor with default color, radius and height
    public Cylinder() {
        super(); // call superclass no-arg constructor Circle()
        this.height = 1.0;
    }

    // Constructor with default radius, color but given height
    public Cylinder(double height) {
        super(); // call superclass no-arg constructor Circle()
        this.height = height;
    }

    // Constructor with default color, but given radius, height
    public Cylinder(double radius, double height) {
        super(radius); // call superclass constructor Circle(radius)
        this.height = height;
    }

    // A public method for retrieving the height
    public double getHeight() {
        return height;
    }

    /**
     * Overrides getArea() to return the surface area of the cylinder
     * Surface area = 2 * PI * radius * height + 2 * base area
     */
    @Override
    public double getArea() {
        return 2 * Math.PI * getRadius() * height + 2 * super.getArea();
    }

    /**
     * Computes the volume of the cylinder.
     * Uses super.getArea() to get the base area (circle area),
     * because getArea() in this class has been overridden to return surface area.
     */
    public double getVolume() {
        return super.getArea() * height; // super.getArea() returns base circle area
    }

    /**
     * Overrides toString() to provide a description of the Cylinder.
     */
    @Override
    public String toString() { // in Cylinder class
        return "Cylinder: subclass of " + super.toString() // uses Circle's toString()
                + " height=" + height;
    }
}
