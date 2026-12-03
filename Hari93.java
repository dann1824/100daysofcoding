import java.util.Scanner;
public class Hari93 {
    
    static void profil(double f) {
    System.out.println("ceil: " + Math.ceil(f));
     System.out.println("floor: " + Math.floor(f));   
      System.out.println("round: " + Math.round(f ));  
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("masukkan bil desimal: ");
        double desim = in.nextDouble();
        profil(desim);
    }
    
}
