public class day94 {
    static int t(int a, int b) {
        return a + b;
    }

    static int k(int a, int b) {
        return a - b;
    }

    static int ka(int a, int b) {
        return a * b;
    }

    static double b(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println("Penjumlahan: " + t(15, 5));
        System.out.println("Pengurangan: " + k(15, 5));
        System.out.println("Perkalian: " + ka(15, 5));
        System.out.println("Pembagian: " + b(15, 5));
    }
}
