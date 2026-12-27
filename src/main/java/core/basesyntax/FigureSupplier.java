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
                return new Square(random.nextInt(100), color);
            case 1:
                return new Circle(color, random.nextInt(100));
            case 2:
                return new Rectangle(color, random.nextInt(100), random.nextInt(100));
            case 3:
                return new RightTriangle(color, random.nextInt(100), random.nextInt(100));
            default:
                return new IsoscelesTrapezoid(color, random.nextInt(100),
                        random.nextInt(100), random.nextInt(100));
        }
    }

    public Figure getDefaultFigure() {
        return new Circle(default_color, default_radius);
    }
}
