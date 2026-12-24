package iniciante;

import java.util.Scanner;

public class Main1007 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();

            int result = ((a * b) - (c * d));

            System.out.printf("DIFERENCA = %d%n", result);
        }
    }
}