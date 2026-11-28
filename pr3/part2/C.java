package pr3.part2;

public class C {
    private final Circle c = new Circle();

    public static void main(String[] args) {
        C example = new C();
        example.method1();
    }

    public void method1() {
        method2(c);
    }

    public static void method2(Circle circle) {
        System.out.println("What is area " + circle.getArea());
    }
}
