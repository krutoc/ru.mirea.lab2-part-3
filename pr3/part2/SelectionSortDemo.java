package pr3.part2;

import java.util.Random;

public class SelectionSortDemo {
    static void selectionSort(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j;
                }
            }
            int first = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = first;
        }
    }

    public static void main(String[] args) {
        int[] numbers = new Random(42).ints(100_000, 0, 1_000_000).toArray();
        StopWatch timer = new StopWatch();
        selectionSort(numbers);
        timer.stop();

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i - 1] > numbers[i]) {
                throw new IllegalStateException("Массив не отсортирован");
            }
        }
        System.out.printf("Отсортировано %,d чисел за %d мс%n",
                numbers.length, timer.getElapsedTime());
    }
}
