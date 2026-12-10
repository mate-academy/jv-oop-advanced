package core.basesyntax;

import java.util.Random;

public class FigureSupplier {
    private static final int FIGURE_COUNT = 5;
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 10;
    private static final int RADIUS_CONST = 10;
    private final Random random = new Random();
    private final ColorSupplier colorSupplier = new ColorSupplier();

    public Figure getRandomFigure() {
        int randomNumber = random.nextInt(FIGURE_COUNT);
        String color = colorSupplier.getRandomColor();

        if (randomNumber == 0) {
            int randomRadius = random.nextInt(MAX_SIZE) + MIN_SIZE;
            return new Circle(color, randomRadius);

        } else if (randomNumber == 1) {
            int randomSide = random.nextInt(MAX_SIZE) + MIN_SIZE;
            return new Square(color, randomSide);

        } else if (randomNumber == 2) {
            int randomLength = random.nextInt(MAX_SIZE) + MIN_SIZE;
            int randomWidth = random.nextInt(MAX_SIZE) + MIN_SIZE;
            return new Rectangle(color, randomLength, randomWidth);

        } else if (randomNumber == 3) {
            int randomFirstLeg = random.nextInt(MAX_SIZE) + MIN_SIZE;
            int randomSecondLeg = random.nextInt(MAX_SIZE) + MIN_SIZE;
            return new RightTriangle(color, randomFirstLeg, randomSecondLeg);

        } else {
            int randomBottomBase = random.nextInt(MAX_SIZE) + MIN_SIZE;
            int randomTopBase = random.nextInt(MAX_SIZE) + MIN_SIZE;
            int randomHeight = random.nextInt(MAX_SIZE) + MIN_SIZE;
            return new IsoscelesTrapezoid(color, randomBottomBase, randomTopBase, randomHeight);
        }
    }

    public Figure getDefaultFigure() {
        int radius = RADIUS_CONST;
        return new Circle("white", RADIUS_CONST);

    }
}
