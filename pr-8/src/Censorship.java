import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Censorship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> badWords = Arrays.asList("бля", "сука", "хуй", "блять", "дурак");

        System.out.print("Введіть текст: ");
        String input = sc.nextLine();

        for (String word : badWords) {
            input = input.replaceAll("(?i)" + word, "***");
        }

        System.out.println("Результат: " + input);
    }
}
