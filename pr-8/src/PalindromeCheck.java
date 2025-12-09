import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть строку: ");
        String input = sc.nextLine().toLowerCase().replaceAll("[^a-zа-я0-9]", "");

        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equals(reversed)) {
            System.out.println("Це паліндром.");
        } else {
            System.out.println("Це не паліндром.");
        }
    }
}
