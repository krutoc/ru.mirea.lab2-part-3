package pr3.part2;

public class Circle {
    private static int numberOfObjects;
    private final double radius;

    public Circle() {
        this(1.0);
    }

    public Circle(double radius) {
        this.radius = radius;
        numberOfObjects++;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }
}
