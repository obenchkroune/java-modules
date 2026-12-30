import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        scanner.close();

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
