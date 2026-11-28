package pr3.part2;

import java.util.Random;

public class LargestCircle {
    public static void main(String[] args) {
        Random random = new Random();
        Circle[] circles = new Circle[5];
        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(1 + random.nextInt(100));
        }

        Circle largest = circles[0];
        for (Circle circle : circles) {
            System.out.printf("Радиус %.0f, площадь %.2f%n", circle.getRadius(), circle.getArea());
            if (circle.getArea() > largest.getArea()) {
                largest = circle;
            }
        }

        System.out.printf("Максимум: радиус %.0f, площадь %.2f%n",
                largest.getRadius(), largest.getArea());
        System.out.println("Создано кругов: " + Circle.getNumberOfObjects());
    }
}
