package pr3.part2;

public class Test {
    private int count;

    public static void main(String[] args) {
        Test example = new Test();
        example.count = 5;
        System.out.println(factorial(example.getCount()));
    }

    public int getCount() {
        return count;
    }

    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
