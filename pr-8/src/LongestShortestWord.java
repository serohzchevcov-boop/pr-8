import java.util.Scanner;

public class LongestShortestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть строку: ");
        String input = sc.nextLine();

        String[] words = input.trim().split("\\s+");

        if (words.length == 0) {
            System.out.println("Немає слів.");
            return;
        }

        String shortest = words[0];
        String longest = words[0];

        for (String w : words) {
            if (w.length() < shortest.length()) shortest = w;
            if (w.length() > longest.length()) longest = w;
        }

        System.out.println("Найкоротше слово: " + shortest + " (" + shortest.length() + ")");
        System.out.println("Найдовше слово: " + longest + " (" + longest.length() + ")");
    }
}
