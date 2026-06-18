package homework18;

public class Parrots {
    private static final double BOA_LENGTH_METERS = 3.8;
    private static final int PARROT_PARTS = 38;
    private static final int MONKEY_PARTS = 5;
    private static final int ELEPHANT_PARTS = 2;

    public static void main(String[] args) {
        double parrotLengthMeters = calculateParrotLength(BOA_LENGTH_METERS);
        double monkeyLengthMeters = calculateMonkeyLength(BOA_LENGTH_METERS);
        double elephantLengthMeters = calculateElephantLength(BOA_LENGTH_METERS);
        double totalLengthMeters = calculateTotalLength(BOA_LENGTH_METERS, parrotLengthMeters, monkeyLengthMeters, elephantLengthMeters);
        printCharacterLengths(BOA_LENGTH_METERS, parrotLengthMeters, monkeyLengthMeters, elephantLengthMeters, totalLengthMeters);
    }
    private static double calculateParrotLength(double boaLengthMeters) {
        return boaLengthMeters / PARROT_PARTS;
    }
    private static double calculateMonkeyLength(double boaLengthMeters) {
        return boaLengthMeters / MONKEY_PARTS;
    }
    private static double calculateElephantLength(double boaLengthMeters) {
        return boaLengthMeters / ELEPHANT_PARTS;
    }
    private static double calculateTotalLength(double boaLengthMeters, double parrotLengthMeters, double monkeyLengthMeters, double elephantLengthMeters) {
        return boaLengthMeters + parrotLengthMeters + monkeyLengthMeters + elephantLengthMeters;
    }

    private static void printCharacterLengths(double boaLengthMeters, double parrotLengthMeters, double monkeyLengthMeters, double elephantLengthMeters, double totalLengthMeters) {
        System.out.println("Рост удава: " + boaLengthMeters + " м");
        System.out.println("Рост попугая: " + parrotLengthMeters + " м");
        System.out.println("Рост мартышки: " + monkeyLengthMeters + " м");
        System.out.println("Рост слоненка: " + elephantLengthMeters + " м");
        System.out.println("Суммарный рост всех персонажей: " + totalLengthMeters + " м");
    }
}