package core.basesyntax;

import java.util.Random;

public class ColorSupplier {
    private Random random = new Random();

    public String getRandomColor() {
        Colors[] color = Colors.values();
        int index = new Random().nextInt(color.length);
        return color[index].name();
    }
}
