package homework19;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        int firstNumber = readInt(scanner, "Введите первое число: ");
        int secondNumber = readInt(scanner, "Введите второе число: ");
        int step = readInt(scanner, "Введите шаг: ");

        if (step <= 0) {
            System.out.println("Шаг должен быть больше 0.");
            return;
        }

        printMultiplicationTable(firstNumber, secondNumber, step);
    }

    public static void printMultiplicationTable(int firstNumber, int secondNumber, int step) {
        int start = Math.min(firstNumber, secondNumber);
        int end = Math.max(firstNumber, secondNumber);

        List<Integer> numbers = buildNumbers(start, end, step);

        int cellWidth = getMaxCellWidth(numbers);

        printHeader(numbers, cellWidth);
        printBody(numbers, cellWidth);
    }

    public static int getCellWidth(int number) {
        String data = String.valueOf(number);
        return data.length();
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: нужно ввести целое число.");
                scanner.nextLine();
            }
        }
    }

    private static List<Integer> buildNumbers(int start, int end, int step) {
        List<Integer> numbers = new ArrayList<>();

        int current = start;
        while (current <= end) {
            numbers.add(current);
            current += step;
        }

        if (numbers.get(numbers.size() - 1) != end) {
            numbers.add(end);
        }

        return numbers;
    }

    private static int getMaxCellWidth(List<Integer> numbers) {
        int maxWidth = 0;

        for (int number : numbers) {
            maxWidth = Math.max(maxWidth, getCellWidth(number));
        }

        for (int row : numbers) {
            for (int col : numbers) {
                int value = row * col;
                maxWidth = Math.max(maxWidth, getCellWidth(value));
            }
        }

        return maxWidth + 1;
    }

    private static void printHeader(List<Integer> numbers, int cellWidth) {
        System.out.printf("%" + cellWidth + "s", "");
        for (int number : numbers) {
            System.out.printf("%" + cellWidth + "d", number);
        }
        System.out.println();
    }

    private static void printBody(List<Integer> numbers, int cellWidth) {
        for (int row : numbers) {
            System.out.printf("%" + cellWidth + "d", row);
            for (int col : numbers) {
                System.out.printf("%" + cellWidth + "d", row * col);
            }
            System.out.println();
        }
    }
}
