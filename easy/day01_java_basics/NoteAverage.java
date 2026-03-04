import java.util.Scanner;

public class NoteAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] notes = new int[5];
        int sum = 0;
        int bestNote = Integer.MIN_VALUE;

        for (int i = 0; i < notes.length; i++) {
            System.out.print("Note " + (i + 1) + ": ");
            notes[i] = input.nextInt();
            sum += notes[i];
            if (notes[i] > bestNote) {
                bestNote = notes[i];
            }
        }

        double average = (double) sum / notes.length;
        System.out.printf("Notendurchschnitt: %.2f%n", average);
        System.out.println("Beste Note: " + bestNote);

        input.close();
    }
}
