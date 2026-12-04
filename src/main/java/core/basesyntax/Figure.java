package core.basesyntax;

public abstract class Figure implements AreaCalculator, Drawable {
    private final String color;

    public Figure(String color) {
        this.color = color;
    }

    public abstract double getArea();

    public abstract void draw();

    public String getColor() {
        return color;

    }
}
