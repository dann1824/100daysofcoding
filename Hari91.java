import java.util.Scanner;
public class Hari91 {
    static int kelilingPersegi(int sisi) {
        return 4 * sisi;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.print("masukkann nilai pertama : ");
        int k1 = in.nextInt();
        System.out.print("masukkan nilai kedua : ");
        int k2 = in.nextInt();

        System.out.println("Keliling sisi : " + kelilingPersegi(k1));
        System.out.println("Keliling sisi : " + kelilingPersegi(k2));
    }
}
