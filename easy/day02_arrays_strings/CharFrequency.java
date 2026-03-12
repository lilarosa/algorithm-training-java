import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class CharFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Text: ");
        String text = input.nextLine();

        Map<Character, Integer> freq = new TreeMap<>();

        // TODO: count a-z, case-insensitive
        // Hint: Character.toLowerCase(ch)

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }

        input.close();
    }
}
