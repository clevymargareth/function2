import java.util.Scanner;

public class SummationRecursive {

    static int sumRecursive(int n) {
        if (n == 0) return 0;         
        return n + sumRecursive(n - 1); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int result = sumRecursive(n);
        System.out.println("Result = " + result);
    }
}
