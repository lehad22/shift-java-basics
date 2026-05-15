package homework202;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class MultiplicationTableToFile {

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

        try {
            printMultiplicationTableToFile(firstNumber, secondNumber, step, "multiplication_table.txt");
        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }

    public static void printMultiplicationTableToFile(int firstNumber, int secondNumber, int step, String fileName)
            throws IOException {
        int start = Math.min(firstNumber, secondNumber);
        int end = Math.max(firstNumber, secondNumber);

        List<Integer> numbers = buildNumbers(start, end, step);
        int cellWidth = getMaxCellWidth(numbers);

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            printHeader(writer, numbers, cellWidth);
            printBody(writer, numbers, cellWidth);
        }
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
                maxWidth = Math.max(maxWidth, getCellWidth(row * col));
            }
        }

        return maxWidth + 1;
    }

    private static void printHeader(PrintWriter writer, List<Integer> numbers, int cellWidth) {
        writer.printf("%" + cellWidth + "s", "");
        for (int number : numbers) {
            writer.printf("%" + cellWidth + "d", number);
        }
        writer.println();
    }

    private static void printBody(PrintWriter writer, List<Integer> numbers, int cellWidth) {
        for (int row : numbers) {
            writer.printf("%" + cellWidth + "d", row);
            for (int col : numbers) {
                writer.printf("%" + cellWidth + "d", row * col);
            }
            writer.println();
        }
    }
}