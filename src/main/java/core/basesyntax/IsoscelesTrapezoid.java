package core.basesyntax;

public class IsoscelesTrapezoid extends Figure {

    private double firstSide;
    private double secondSide;
    private double height;
    private String color;

    public IsoscelesTrapezoid(String color, double firstSide, double secondSide, double height) {
        super(color);
        this.firstSide = firstSide;
        this.secondSide = secondSide;
        this.height = height;
    }

    @Override
    public double getArea() {
        return (firstSide + secondSide) * height / 2;
    }

    @Override
    public void draw() {
        System.out.println("Isosceles trapezoid with sides and height" + firstSide + " , "
                + secondSide + " and " + height + " has area "
                + getArea() + " and color: " + getColor());
    }
}
