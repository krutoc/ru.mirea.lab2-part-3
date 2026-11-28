package pr3.part2;

public class F {
    int i;
    static String s;

    void imethod() {
        System.out.println("Метод экземпляра");
    }

    static void smethod() {
        System.out.println("Статический метод");
    }

    public static void main(String[] args) {
        F f = new F();
        System.out.println(f.i); // 1
        System.out.println(f.s); // 2
        f.imethod(); // 3
        f.smethod(); // 4
        // System.out.println(F.i); // 5: нужен объект
        System.out.println(F.s); // 6
        // F.imethod(); // 7: нужен объект
        F.smethod(); // 8
    }
}
