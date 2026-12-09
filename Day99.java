
import java.util.Scanner;

public class day99 {
    static int poin(int[] pMenti, int bonus){
        int total = 0;

        for (int i = 0; i < pMenti.length; i++) {
            total = total + pMenti[i];
            
        }
        return total + bonus;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int[] pMenti = new int[3];
        System.out.print("poinMenti= ");

        for(int i = 0; i < pMenti.length; i++){
            pMenti[i] = in.nextInt();

        }
        System.out.print("bonus= ");
        int bonus = in.nextInt();

        int hasil = poin(pMenti, bonus);

        System.out.println("Total Poin Batch : " + hasil);
    }
}
