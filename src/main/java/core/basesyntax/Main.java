package core.basesyntax;

public class Main {
    private static final int FIGURES_COUNT = 6;
    private static final int HALF = 2;

    public static void main(String[] args) {
        Figure[] figures = new Figure[FIGURES_COUNT];
        FigureSupplier figureSupplier = new FigureSupplier();

        for (int i = 0; i < figures.length / HALF; i++) {
            figures[i] = figureSupplier.getRandomFigure();
        }

        for (int i = figures.length / HALF; i < figures.length; i++) {
            figures[i] = figureSupplier.getDefaultFigure();
        }

        for (int i = 0; i < figures.length; i++) {
            figures[i].draw();
        }
    }
}
