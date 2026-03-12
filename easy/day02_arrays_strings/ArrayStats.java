import java.util.Scanner;

public class ArrayStats {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("n: ");
        int n = input.nextInt();

        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = input.nextInt();
        }

        // TODO: compute min, max, sum
        int min = numbers.length > 0 ? numbers[0] : 0;
        int max = numbers.length > 0 ? numbers[0] : 0;
        long sum = 0;

        for (int value : numbers) {
            // TODO: update min/max and sum
        }

        double avg = n == 0 ? 0.0 : (double) sum / n;

        System.out.println("min=" + min);
        System.out.println("max=" + max);
        System.out.println("sum=" + sum);
        System.out.printf("avg=%.2f%n", avg);

        input.close();
    }
}
