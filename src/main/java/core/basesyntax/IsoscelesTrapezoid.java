package core.basesyntax;

public class IsoscelesTrapezoid extends Figure {
    private double bottomBase;
    private double topBase;
    private double height;

    public IsoscelesTrapezoid(String color, double bottomBase, double topBase, double height) {
        super(color);
        this.bottomBase = bottomBase;
        this.topBase = topBase;
        this.height = height;
    }

    @Override
    public double getArea() {
        double isoscelesTrapezoid = ((bottomBase + topBase) * height) / 2;
        return isoscelesTrapezoid;
    }

    @Override
    public void draw() {
        System.out.println("Figure: isoscelesTrapezoid, area: " + getArea() + " sq. units., bottomBase: " + bottomBase +
                " units, topBase: " + topBase + " units, height: " + height + " units, color: " + getColor());
    }
}
