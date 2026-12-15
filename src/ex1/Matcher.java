package ex1;

public class Matcher {

    public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
        if (actual.length != expected.length) {
            return false;
        }

        return withinDelta(expected, actual, clipLimit, delta);
    }

    private boolean withinDelta(int[] expected, int[] actual, int clipLimit, int delta) {
        for (int i = 0; i < actual.length; i++) {
            int value = clip(actual[i], clipLimit);
            if (Math.abs(expected[i] - value) > delta) {
                return false;
            }
        }
        return true;
    }

    private int clip(int value, int clipLimit) {
        return Math.min(value, clipLimit);
    }
}
