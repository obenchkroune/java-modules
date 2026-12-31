import java.util.NoSuchElementException;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            long store = 0;

            int currentWeek = 0;
            while (!scanner.hasNext("42")) {
                currentWeek++;

                scanner.next("Week");
                int week = scanner.nextInt();

                if (week != currentWeek) {
                    throw new NoSuchElementException();
                }

                store = store * 10 + getMinGrade(scanner);
                if (currentWeek == 18) {
                    break;
                }
            }
            long reversed = 0;
            while (store > 0) {
                reversed = reversed * 10 + (store % 10);
                store /= 10;
            }

            for (int week = 1; reversed != 0; week++) {
                int grade = (int) (reversed % 10);
                reversed /= 10;
                System.out.printf("Week %d ", week);
                printBar(grade);
            }
        } catch (NoSuchElementException _) {
            System.err.println("IllegalArgument");
            System.exit(-1);
        }
    }

    private static void printBar(int length) {
        for (int i = 0; i < length; i++) {
            System.out.print('=');
        }
        System.out.print(">\n");
    }

    private static int getMinGrade(Scanner scanner) {
        int grade = 9;

        for (int i = 0; i < 5; i++) {
            int curr = scanner.nextInt();
            if (curr < grade) {
                grade = curr;
            }
        }
        return grade;
    }
}
