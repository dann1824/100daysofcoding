import java.util.Scanner;
public class Hari95 {
    static double tambah(double a, double b) {
        return a + b;
    }
    static double kurang(double a, double b) {
        return a - b;
    }
    static double kali(double a, double b) {
        return a * b;
    }
    static double bagi(double a, double b) {
        return a / b;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Angka pertama: ");
        double x = in.nextDouble();
        System.out.print("Angka kedua: ");
        double y = in.nextDouble();
    System.out.println();
        System.out.println("Penjumlahan: " + tambah(x, y));
    System.out.println("Pengurangan: " + kurang(x, y));
        System.out.println("Perkalian: " + kali(x, y));
    System.out.println("Pembagian: " + bagi(x, y));
    }
}
