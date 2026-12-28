package core.basesyntax;

import java.util.Random;

public class FigureSupplier {

    private static final int figure_count_limit = 5;
    private static final int size_limit = 100;
    private static final int default_radius = 10;
    private static final String default_color = "WHITE";

    private Random random = new Random();
    private ColorSupplier colorSupplier = new ColorSupplier();

    public Figure getRandomFigure() {
        String color = colorSupplier.getRandomColor();

        switch (random.nextInt(figure_count_limit)) {
            case 0:
                int side = random.nextInt(size_limit);
                return new Square(side, color);
            case 1:
                int radius = random.nextInt(size_limit);
                return new Circle(color, radius);
            case 2:
                int side1 = random.nextInt(size_limit);
                int side2 = random.nextInt(size_limit);
                return new Rectangle(color, side1, side2);
            case 3:
                int firstLeg = random.nextInt(size_limit);
                int secondLeg = random.nextInt(size_limit);
                return new RightTriangle(color, firstLeg, secondLeg);
            default:
                int firstSide = random.nextInt(size_limit);
                int secondSide = random.nextInt(size_limit);
                int height = random.nextInt(size_limit);
                return new IsoscelesTrapezoid(color, firstSide, secondSide, height);
        }
    }

    public Figure getDefaultFigure() {
        return new Circle(default_color, default_radius);
    }
}
