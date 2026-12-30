import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int result = 0;
        for (int nbr = scanner.nextInt(); nbr != 42; nbr = scanner.nextInt()) {
            if (isPrime(sumOfDigits(nbr))) {
                result += 1;
            }
        }
        scanner.close();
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
