package core.basesyntax;

import java.util.Random;

public class ColorSupplier {
    private final String[] colors = {"red", "blue", "green", "white", "black", "yellow"};
    private final Random random = new Random();

    public String getRandomColor() {
       String randomColor = colors[random.nextInt(colors.length)];
    return randomColor;
    }
}
