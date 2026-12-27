package core.basesyntax;

public abstract class Figure implements Calculator, DrawFigure {

    private String color;

    public Figure(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return "Figure with color: " + color;
    }
}


