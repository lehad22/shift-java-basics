package homework201;

import java.util.Scanner;

public class StringReplace {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите строку: ");
            String inputString = scanner.nextLine();
            if (!isValidInputString(inputString)) {
                return;
            }
            System.out.print("Введите символ для поиска: ");
            String targetSymbol = scanner.nextLine();
            if (!isValidTargetSymbol(targetSymbol)) {
                return;
            }
            String inputStringWithoutExtraSpaces = deleteExtraSpaces(inputString);
            String resultString = replaceSymbolWithSpaces(inputStringWithoutExtraSpaces, targetSymbol);
            System.out.println(inputStringWithoutExtraSpaces + " -> " + resultString);
        }
    }

    private static boolean isValidInputString(String inputString) {
        String inputStringWithoutExtraSpaces = deleteExtraSpaces(inputString);
        if (inputStringWithoutExtraSpaces.length() <= 1) {
            System.out.println("Ошибка: строка не должна быть пустой или состоять из одного символа.");
            return false;
        }
        if (!containsOnlyLettersAndSpaces(inputStringWithoutExtraSpaces)) {
            System.out.println("Ошибка: строка должна содержать только буквы и пробелы.");
            return false;
        }
        return true;
    }
    private static boolean containsOnlyLettersAndSpaces(String inputString) {
        for (int i = 0; i < inputString.length(); i++) {
            char currentSymbol = inputString.charAt(i);
            if (currentSymbol != ' ' && !Character.isLetter(currentSymbol)) {
                return false;
            }
        }
        return true;
    }
    private static boolean isValidTargetSymbol(String targetSymbol) {
        if (targetSymbol.length() != 1) {
            System.out.println("Ошибка: нужно ввести ровно один символ.");
            return false;
        }
        if (" ".equals(targetSymbol)) {
            System.out.println("Ошибка: пробел нельзя использовать как символ поиска.");
            return false;
        }
        return true;
    }
    public static String deleteExtraSpaces(String text) {
        StringBuilder result = new StringBuilder();
        boolean previousWasSpace = true;
        for (int i = 0; i < text.length(); i++) {
            char currentSymbol = text.charAt(i);
            if (currentSymbol == ' ') {
                if (!previousWasSpace) {
                    result.append(currentSymbol);
                }
                previousWasSpace = true;
            } else {
                result.append(currentSymbol);
                previousWasSpace = false;
            }
        }
        if (result.length() > 0 && result.charAt(result.length() - 1) == ' ') {
            result.deleteCharAt(result.length() - 1);
        }
        return result.toString();
    }
    public static String replaceSymbolWithSpaces(String text, String targetSymbol) {
        String replacedText = text.replace(targetSymbol, " ");
        return deleteExtraSpaces(replacedText);
    }
}