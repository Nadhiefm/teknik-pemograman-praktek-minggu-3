/**
 * Test program for Cylinder class.
 */
public class TestCylinder { // save as "TestCylinder.java"
    public static void main(String[] args) {
        // Declare and allocate a new instance of cylinder
        // with default color, radius, and height
        Cylinder c1 = new Cylinder();
        System.out.println("Cylinder:");
        System.out.println("  radius=" + c1.getRadius());
        System.out.println("  height=" + c1.getHeight());
        System.out.println("  base area=" + c1.getVolume() / c1.getHeight()); // base area from volume
        System.out.println("  surface area=" + c1.getArea());
        System.out.println("  volume=" + c1.getVolume());
        System.out.println("  toString: " + c1.toString());
        System.out.println();

        // Declare and allocate a new instance of cylinder
        // specifying height, with default color and radius
        Cylinder c2 = new Cylinder(10.0);
        System.out.println("Cylinder:");
        System.out.println("  radius=" + c2.getRadius());
        System.out.println("  height=" + c2.getHeight());
        System.out.println("  base area=" + c2.getVolume() / c2.getHeight());
        System.out.println("  surface area=" + c2.getArea());
        System.out.println("  volume=" + c2.getVolume());
        System.out.println("  toString: " + c2.toString());
        System.out.println();

        // Declare and allocate a new instance of cylinder
        // specifying radius and height, with default color
        Cylinder c3 = new Cylinder(2.0, 10.0);
        System.out.println("Cylinder:");
        System.out.println("  radius=" + c3.getRadius());
        System.out.println("  height=" + c3.getHeight());
        System.out.println("  base area=" + c3.getVolume() / c3.getHeight());
        System.out.println("  surface area=" + c3.getArea());
        System.out.println("  volume=" + c3.getVolume());
        System.out.println("  toString: " + c3.toString());
        System.out.println();

        // Test Circle separately to show getArea() returns circle area
        Circle circle = new Circle(5.0, "blue");
        System.out.println("Circle:");
        System.out.println("  radius=" + circle.getRadius());
        System.out.println("  color=" + circle.getColor());
        System.out.println("  area=" + circle.getArea());
        System.out.println("  toString: " + circle.toString());
    }
}
