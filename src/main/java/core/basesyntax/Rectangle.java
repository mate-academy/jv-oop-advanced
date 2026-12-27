package core.basesyntax;

public class Rectangle extends Figure {
    private double side1;
    private double side2;

    public Rectangle(String color, int side1, int side2) {
        super(color);
        this.side1 = side1;
        this.side2 = side2;
    }

    @Override
    public int getArea() {
        return (int) ((double) (side1 * side2) / 2);
    }

    @Override
    public void draw() {
        System.out.println("Rectangle with sides " + side1 + " and "
                + side1 + " has area " + getArea() + " and color: " + getColor());
    }
}
