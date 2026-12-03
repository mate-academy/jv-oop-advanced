package core.basesyntax;

import java.util.Random;

public class FigureSupplier {
    private final Random random = new Random();
    private final ColorSupplier colorSupplier = new ColorSupplier();

    public Figure getRandomFigure() {
        int randomNumber = random.nextInt(5);

        String color = colorSupplier.getRandomColor();

        if (randomNumber == 0) {
            Figure figure = new Circle(color, 10);
            return figure;

        } else if (randomNumber == 1) {
            Figure figure = new Square(color, 10);
            return figure;


        } else if (randomNumber == 2) {
            Figure figure = new Rectangle(color, 10, 5);
            return figure;

        } else if (randomNumber == 3) {
            Figure figure = new RightTriangle(color, 10, 5);
            return figure;

        } else {
            Figure figure = new IsoscelesTrapezoid(color, 10, 5, 6);
            return figure;
        }
    }

    public Figure getDefaultFigure() {
        Figure figure = new Circle("white", 10);
        return figure;

    }
}
