import java.util.Scanner;

public class PasswordStrength {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Passwort eingeben: ");
        String password = input.nextLine();

        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasUpper = password.matches(".*[A-Z].*");

        if (password.length() < 8) {
            System.out.println("weak");
        } else if (hasDigit && hasUpper) {
            System.out.println("strong");
        } else if (hasDigit) {
            System.out.println("medium");
        } else {
            System.out.println("weak");
        }

        input.close();
    }
}
