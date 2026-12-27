package core.basesyntax;

public class IsoscelesTrapezoid extends Figure {

    private double firstSide;
    private double secondSide;
    private double high;
    private String color;

    public IsoscelesTrapezoid(String color, double firstSide, double secondSide, double high) {
        super(color);
        this.firstSide = firstSide;
        this.secondSide = secondSide;
        this.high = high;
    }

    @Override
    public int getArea() {
        return (int) ((double) ((firstSide + secondSide) * high) / 2);
    }

    @Override
    public void draw() {
        System.out.println("Isosceles trapezoid with sides " + firstSide + " and "
                + secondSide + " has area " + getArea() + " and color: " + getColor());
    }
}
