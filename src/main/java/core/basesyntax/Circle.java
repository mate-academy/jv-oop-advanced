package core.basesyntax;

public class Circle extends Figure {
    private final double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        double circleArea = 3.14 * (radius * radius);
        return circleArea;
    }

    @Override
    public void draw() {
        System.out.println("Figure: circle, area: " + getArea() + " sq. units., radius: "
                + radius + " units, color: " + getColor());
    }

}



