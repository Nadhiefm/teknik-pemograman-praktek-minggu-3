public class Square extends Rectangle {

    // No-arg constructor
    public Square() {
        super();
    }

    // Constructor with side
    public Square(double side) {
        super(side, side);
    }

    // Constructor with side, color, and filled
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Getter for side
    public double getSide() {
        return getWidth();
    }

    // Setter for side
    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // Override setWidth to maintain square geometry
    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // Override setLength to maintain square geometry
    @Override
    public void setLength(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // toString method
    @Override
    public String toString() {
        return "A Square with side=" + getSide() + ", which is a subclass of " + super.toString();
    }
}
