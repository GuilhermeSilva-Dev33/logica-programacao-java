package iniciante;

import java.util.Scanner;

public class Main1004 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int multiplicationResult = a * b;

            System.out.printf("PROD = %d%n", multiplicationResult);
        }
    }
}