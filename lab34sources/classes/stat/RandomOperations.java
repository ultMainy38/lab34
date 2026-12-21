package classes.stat;

import java.util.ArrayList;
import java.util.Random;

public final class RandomOperations {
    private static final Random RANDOM = new Random();

    private RandomOperations() {}

    public static int randInt(int l, int r) {
        return l + RANDOM.nextInt(r - l + 1);
    }

    public static double possibility() {
        return RANDOM.nextDouble();
    }

    public static <type> type choice(ArrayList<type> array) {
        return array.get(RANDOM.nextInt(array.size()));
    }
    public static <type> type choice(type[] array) {
        return array[RANDOM.nextInt(array.length)];

    }

    public static boolean checkChance(int percentage) {
        return RANDOM.nextInt(100) <= percentage;
    }
}
