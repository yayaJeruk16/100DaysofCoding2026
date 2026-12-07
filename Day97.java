import java.util.Scanner;

public class day97 {
    static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        System.out.print("Deret Fibonacci 1 sampai " + n + " : ");

        for (int i = 1; i <= n; i++) {
            System.out.print(fib(i) + " ");
        }

     
    }
}
