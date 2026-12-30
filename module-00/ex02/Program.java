import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        int result = 0;
        try (Scanner scanner = new Scanner(System.in)) {
            while (!scanner.hasNext("42")) {
                if (isPrime(sumOfDigits(scanner.nextInt()))) {
                    result += 1;
                }
            }
        }
        System.out.printf("Count of coffee-request : %d\n", result);
    }

    private static int sumOfDigits(int n) {
        int result = 0;

        while (n != 0) {
            result += n % 10;
            n /= 10;
        }
        return result;
    }

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        boolean result = true;

        for (int i = 3; i * i <= n; i++) {
            if (n % i == 0) {
                result = false;
                break;
            }
        }
        return result;
    }
}
