import java.util.Scanner;

public class CamelCaseConverter {
    public static String toCamelCase(String s) {
        s = s.toLowerCase();
        StringBuilder result = new StringBuilder();

        boolean makeUpper = false;

        for (char c : s.toCharArray()) {
            if (c == '-' || c == '_') {
                makeUpper = true;
            } else {
                if (makeUpper) {
                    result.append(Character.toUpperCase(c));
                    makeUpper = false;
                } else {
                    result.append(c);
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть строку: ");
        String input = sc.nextLine();

        System.out.println("camelCase: " + toCamelCase(input));
    }
}
