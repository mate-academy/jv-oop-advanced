package core.basesyntax;

public class Square extends Figure {

    private int side;

    public Square(int side, String color) {
        super(color);
        this.side = side;
    }

    @Override
    public int getArea() {
        return (int) side * side;
    }

    @Override
    public void draw() {
        System.out.println("Square with side " + side + " has an area " + getArea()
                + " and color: " + getColor());

    }
}

