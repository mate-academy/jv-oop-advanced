package core.basesyntax;

public class RightTriangle extends Figure {

    private double firstLeg;
    private double secondLeg;

    public RightTriangle(String color, int secondLeg, int firstLeg) {
        super(color);
        this.secondLeg = secondLeg;
        this.firstLeg = firstLeg;
    }

    @Override
    public int getArea() {
        return (int) ((double) (firstLeg * secondLeg) / 2);
    }

    @Override
    public void draw() {
        System.out.println("Right triangle with legs " + firstLeg
                + " and " + secondLeg + " has an area " + getArea()
                + " and color: " + getColor());
    }
}
