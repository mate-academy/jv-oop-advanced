package core.basesyntax;

public abstract class Figure {
    public Figure(String color) {
            this.color = color;
    }

    public abstract double getArea();
    public abstract void draw();

    private final String color;
    public String getColor() {
        return color;

    }
}
