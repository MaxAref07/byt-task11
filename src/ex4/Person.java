package ex4;

public class Person {
    private final String last;
    private final String first;
    private final String middle;

    public Person(String last, String first, String middle) {
        this.last = last;
        this.first = first;
        this.middle = middle;
    }

    public String getLast() {
        return last;
    }

    public String getFirst() {
        return first;
    }

    public String getMiddle() {
        return middle;
    }

    public String getFullName() {
        if (middle != null) {
            return first + " " + middle + " " + last;
        }
        return first + " " + last;
    }

    public String formatLastFirst() {
        if (middle != null) {
            return last + ", " + first + " " + middle;
        }
        return last + ", " + first;
    }

    @Override
    public String toString() {
        return formatLastFirst();
    }
}
