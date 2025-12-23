import java.util.Scanner;

public class Fibonacci {

    static int fibonacci(int month) {
        if (month <= 0) {
            return 0;                   
        }
        if (month == 1 || month == 2) {
            return 1;                   
        }
        return fibonacci(month - 1) + fibonacci(month - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        int result = fibonacci(month);
        System.out.println("Total guinea pig pairs at month " 
                            + month + " = " + result);
    }
}
