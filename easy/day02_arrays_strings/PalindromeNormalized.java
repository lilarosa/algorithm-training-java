import java.util.Scanner;

public class PalindromeNormalized {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Text: ");
        String text = input.nextLine();

        String normalized = normalize(text);
        boolean palindrome = isPalindrome(normalized);

        System.out.println(palindrome);
        input.close();
    }

    // Keep only letters/digits, lowercase.
    static String normalize(String text) {
        StringBuilder sb = new StringBuilder();

        // TODO: build normalized string
        // Hint: Character.isLetterOrDigit(ch)

        return sb.toString();
    }

    static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        // TODO: two-pointer check

        return true;
    }
}
