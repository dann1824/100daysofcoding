import java.util.Scanner;

public class TheWINNER {
    public static void main(String[] args) {
        Scanner LESTSGOOO = new Scanner(System.in);
        int n = LESTSGOOO.nextInt();
        if (n == 100) {
            System.out.println("SELAMAT! KAMU TELAH MENYELESAIKAN 100 DAYS OF CODING!");
            System.out.println("Seratus hari bukan akhir, tetapi awal perjalananmu sebagai programmer.");
            System.out.println("Teruslah belajar, teruslah berkarya, dan jangan pernah berhenti membuat kode!");
        } else {
            int z = 100 - n;
            System.out.println("TETAP SEMANGAT! TINGGAL " + z + " HARI LAGI.");
        }
    }
}
