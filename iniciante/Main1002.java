package iniciante;

import java.util.Scanner;
import java.util.Locale;

public class Main1002 {
    private static final double PI = 3.14159;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        try (Scanner sc = new Scanner(System.in)) {
            double radiusCircle = sc.nextDouble();
            double areaCircle = PI * (radiusCircle * radiusCircle);
            System.out.printf("A=%.4f%n", areaCircle);
        }
    }
}