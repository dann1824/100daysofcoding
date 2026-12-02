import java.util.Scanner;
public class Hari92 {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.println("masukkan 2 nilai desimal ");
        System.out.print("nilai x: ");
        double x = in.nextDouble();
        System.out.print("nilai y: ");
        double y = in.nextDouble();
System.out.println();
        System.out.println("nilai X");
         System.out.println("ceil  = " + Math.ceil(x));
        System.out.println("floor = " + Math.floor(x));
        System.out.println("round = " + Math.round(x));
System.out.println();
        System.out.println("Nilai Y");
        System.out.println("ceil  = " + Math.ceil(y));
        System.out.println("floor = " + Math.floor(y));
        System.out.println("round = " + Math.round(y));
    }
}
