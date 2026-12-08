import java.util.Scanner;

public class day98 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
    
        int n = in.nextInt();

      System.out.print("Bilangan Prima 1-" + n + " : ");
        for (int i = 2; i <= n; i++) {
            boolean prima = true;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(i + " ");
            }
        }
      
    }
}
