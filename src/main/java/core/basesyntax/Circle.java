package core.basesyntax;

public class Circle extends Figure {

    private static final double letter_p = 3.14;
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return radius * radius * letter_p;
    }

    @Override
    public void draw() {
        System.out.println("Circle with radius " + radius + " has an area "
                + getArea() + " and color: " + getColor());
    }
}
