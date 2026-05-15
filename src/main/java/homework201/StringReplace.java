package homework201;

import java.util.Scanner;

public class StringReplace {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String source = scanner.nextLine();

        System.out.print("Введите символ для поиска: ");
        String input = scanner.nextLine();

        if (input.length() != 1) {
            System.out.println("Ошибка: нужно ввести ровно один символ.");
            return;
        }

        char targetChar = input.charAt(0);

        if (targetChar == ' ') {
            System.out.println("Ошибка: пробел нельзя использовать как символ поиска.");
            return;
        }

        String normalizedSource = normalizeSpaces(source);
        String changed = replaceCharWithSpaces(normalizedSource, targetChar);

        if (normalizedSource.equals(changed)) {
            System.out.println("После преобразований строка не изменилась.");
        } else {
            System.out.println(normalizedSource + " -> " + changed);
        }
    }

    public static String normalizeSpaces(String text) {
        return text.trim().replaceAll("\\s+", " ");
    }

    public static String replaceCharWithSpaces(String text, char targetChar) {
        String replaced = text.replace(targetChar, ' ');
        return normalizeSpaces(replaced);
    }
}
