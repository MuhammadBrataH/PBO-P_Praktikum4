public class Square extends Rectangle {

    // No-arg constructor
    public Square() {
        super(1.0, 1.0);
    }

    // Constructor dengan side
    public Square(double side) {
        super(side, side);
    }

    // Constructor dengan semua parameter
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Override setWidth dan setLength agar tetap square
    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setLength(double side) {
        super.setLength(side);
        super.setWidth(side);
    }

    public double getSide() {
        return getWidth(); // width == length
    }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // Override toString
    @Override
    public String toString() {
        return "A Square with side=" + getSide() + ", which is a subclass of " + super.toString();
    }
}
