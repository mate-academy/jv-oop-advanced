package core.basesyntax;

import java.util.Random;

public class ColorSupplier {
   private String[] colors = {"red", "blue", "green", "white", "black", "yellow"};
    private Random random = new Random();

    public String getRandomColor() {
    String randomColor = colors[random.nextInt(colors.length)];
    return randomColor;
    }
}
