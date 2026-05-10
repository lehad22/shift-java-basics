package homework18;

public class Parrots {
    public static void main(String[] args) {
        double boaLengthMeters = 3.8;

        double parrotLengthMeters = boaLengthMeters / 38;
        double monkeyLengthMeters = boaLengthMeters / 5;
        double elephantLengthMeters = boaLengthMeters / 2;

        double totalLengthMeters = boaLengthMeters
                + parrotLengthMeters
                + monkeyLengthMeters
                + elephantLengthMeters;

        System.out.println("Рост удава: " + boaLengthMeters + " м");
        System.out.println("Рост попугая: " + parrotLengthMeters + " м");
        System.out.println("Рост мартышки: " + monkeyLengthMeters + " м");
        System.out.println("Рост слоненка: " + elephantLengthMeters + " м");
        System.out.println("Суммарный рост всех персонажей: " + totalLengthMeters + " м");
    }
}

