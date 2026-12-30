public class Program {

    public static void main(String[] args) {
        int input = 479598;
        int result = 0;

        while (input > 0) {
            result += input % 10;
            input /= 10;
        }
        System.out.println(result);
    }
}
