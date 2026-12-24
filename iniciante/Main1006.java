package iniciante;

import java.util.Scanner;
import java.util.Locale;

public class Main1006 {
    private static final int GRADE_WEIGHT_A = 2;
    private static final int GRADE_WEIGHT_B = 3;
    private static final int GRADE_WEIGHT_C = 5;
    private static final int TOTAL_WEIGHT = GRADE_WEIGHT_A + GRADE_WEIGHT_B + GRADE_WEIGHT_C;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        try (Scanner sc = new Scanner(System.in)) {
            double gradeA = sc.nextDouble();
            double gradeB = sc.nextDouble();
            double gradeC = sc.nextDouble();

            double averageResult = ((gradeA * GRADE_WEIGHT_A) + (gradeB * GRADE_WEIGHT_B) + (gradeC * GRADE_WEIGHT_C))
                    / TOTAL_WEIGHT;

            System.out.printf("MEDIA = %.1f%n", averageResult);
        }
    }
}