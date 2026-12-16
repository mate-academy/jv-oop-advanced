package core.basesyntax;

import java.util.Random;

public class FigureSupplier {
    private static final int FIGURE_COUNT = 5;
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 10;
    private static final int DEFAULT_RADIUS = 10;
    private final Random random = new Random();
    private final ColorSupplier colorSupplier = new ColorSupplier();

    private int getRandomSize() {
        return random.nextInt(MAX_SIZE) + MIN_SIZE;
    }

    public Figure getRandomFigure() {
        int randomNumber = random.nextInt(FIGURE_COUNT);
        Color color = colorSupplier.getRandomColor();

        if (randomNumber == 0) {
            int randomRadius = getRandomSize();
            return new Circle(color, randomRadius);

        } else if (randomNumber == 1) {
            int randomSide = getRandomSize();
            return new Square(color, randomSide);

        } else if (randomNumber == 2) {
            int randomLength = getRandomSize();
            int randomWidth = getRandomSize();
            return new Rectangle(color, randomLength, randomWidth);

        } else if (randomNumber == 3) {
            int randomFirstLeg = getRandomSize();
            int randomSecondLeg = getRandomSize();
            return new RightTriangle(color, randomFirstLeg, randomSecondLeg);

        } else {
            int randomBottomBase = getRandomSize();
            int randomTopBase = getRandomSize();
            int randomHeight = getRandomSize();
            return new IsoscelesTrapezoid(color, randomBottomBase, randomTopBase, randomHeight);
        }
    }

    public Figure getDefaultFigure() {
        return new Circle(Color.WHITE, DEFAULT_RADIUS);
    }
}
