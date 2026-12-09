package core.basesyntax;

import java.util.Random;

public class FigureSupplier {
    private static final int FIGURE_COUNT = 5;
    private static final int MAX_SIZE = 10;
    private static final double DEFAULT_RADIUS = 10;
    private static final String DEFAULT_COLOR = Colors.WHITE.name();

    private final Random random = new Random();
    private final ColorSupplier colorSupplier = new ColorSupplier();

    public Figure getRandomFigure() {
        int figureNumber = random.nextInt(FIGURE_COUNT);
        String color = colorSupplier.getRandomColor();
        switch (figureNumber) {
            case 0: {
                double radius = getRandomSize();
                return new Circle(radius, color);
            }
            case 1: {
                double side = getRandomSize();
                return new Square(side, color);
            }
            case 2: {
                double width = getRandomSize();
                double height = getRandomSize();
                return new Rectangle(width, height, color);
            }
            case 3: {
                double firstLeg = getRandomSize();
                double secondLeg = getRandomSize();
                return new RightTriangle(firstLeg, secondLeg, color);
            }
            default: {
                double firstBase = getRandomSize();
                double secondBase = getRandomSize();
                double height = getRandomSize();
                return new IsoscelesTrapezoid(firstBase, secondBase, height, color);
            }
        }
    }

    public Figure getDefaultFigure() {
        return new Circle(DEFAULT_RADIUS, DEFAULT_COLOR);
    }

    private int getRandomSize() {
        return random.nextInt(MAX_SIZE) + 1;
    }
}
