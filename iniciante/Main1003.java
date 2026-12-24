package iniciante;

import java.util.Scanner;

public class Main1003 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int sumResult = a + b;

            System.out.printf("SOMA = %d%n", sumResult);
        }
    }
}