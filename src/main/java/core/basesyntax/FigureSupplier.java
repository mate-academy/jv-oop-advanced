package core.basesyntax;

import java.util.Random;

public class FigureSupplier {
    private final Random random = new Random();
    private final ColorSupplier colorSupplier = new ColorSupplier();

    public Figure getRandomFigure() {
        int randomNumber = random.nextInt(5);

        String color = colorSupplier.getRandomColor();

        if (randomNumber == 0) {
            return new Circle(color, 10);;

        } else if (randomNumber == 1) {
            return new Square(color, 10);

        } else if (randomNumber == 2) {
            return new Rectangle(color, 10, 5);

        } else if (randomNumber == 3) {
            return new RightTriangle(color, 10, 5);

        } else {
            return new IsoscelesTrapezoid(color, 10, 5, 6);
        }
    }

    public Figure getDefaultFigure() {
        return new Circle("white", 10);

    }
}
