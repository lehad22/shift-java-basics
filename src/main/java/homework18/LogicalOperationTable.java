package homework18;

public class LogicalOperationTable {
    public static void main(String[] args) {
        System.out.printf("%-7s %-7s %-9s %-8s %-9s %-7s%n",
                "P", "Q", "P AND Q", "P OR Q", "P XOR Q", "NOT P");

        boolean p = false;
        boolean q = false;
        System.out.printf("%-7s %-7s %-9s %-8s %-9s %-7s%n",
                p, q, (p && q), (p || q), (p ^ q), (!p));

        p = true;
        q = false;
        System.out.printf("%-7s %-7s %-9s %-8s %-9s %-7s%n",
                p, q, (p && q), (p || q), (p ^ q), (!p));

        p = false;
        q = true;
        System.out.printf("%-7s %-7s %-9s %-8s %-9s %-7s%n",
                p, q, (p && q), (p || q), (p ^ q), (!p));

        p = true;
        q = true;
        System.out.printf("%-7s %-7s %-9s %-8s %-9s %-7s%n",
                p, q, (p && q), (p || q), (p ^ q), (!p));
    }
}
