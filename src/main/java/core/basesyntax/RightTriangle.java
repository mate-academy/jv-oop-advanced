package core.basesyntax;

public class RightTriangle extends Figure {
    private final double firstLeg;
    private final double secondLeg;

    public RightTriangle(String color, double firstLeg, double secondLeg) {
        super(color);
        this.firstLeg = firstLeg;
        this.secondLeg = secondLeg;
    }

    @Override
    public double getArea() {
        double rightTriangle = (firstLeg * secondLeg) / 2;
        return rightTriangle;
    }

    @Override
    public void draw() {
        System.out.println("Figure: rightTriangle, area: " + getArea() + " sq. units., firstLeg: "
                + firstLeg + " units, secondLeg: " + secondLeg + " units, color: " + getColor());
    }
}
