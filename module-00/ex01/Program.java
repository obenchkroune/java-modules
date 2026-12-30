import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        int number;
        try (Scanner scanner = new Scanner(System.in)) {
            number = scanner.nextInt();
        }

        if (number < 2) {
            System.err.println("IllegalArgument");
            return;
        }

        boolean isPrime = true;
        int i = 3;
        for (; i * i <= number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        System.out.printf("%b %d\n", isPrime, i - 1);
    }
}
