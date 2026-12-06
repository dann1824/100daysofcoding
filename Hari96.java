import java.util.Scanner;
public class Hari96 {
    static int luasPersegiPanjang(int panjang, int lebar) {
        return panjang * lebar;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Panjang: ");
        int p = in.nextInt();
        System.out.print("Lebar: ");
        int l = in.nextInt();
        int luas = luasPersegiPanjang(p, l);
        System.out.println("Luas: " + luas);
    }
}
