//import java.util.Scanner;
public class Hari94 {
    
    static void profil(String nama, double a, double b) {
    System.out.println(nama);
    tanda();
  System.out.println();  
    System.out.println("nilai: \nA: 189.56, \nB: 99.45" );
    System.out.println();
    tanda();
    
    System.out.println();
    System.out.println("Nilai A");
    System.out.println("ceil: " + Math.ceil(a));
     System.out.println("floor: " + Math.floor(a));   
      System.out.println("round: " + Math.round(a ));  
    System.out.println();
    
    tanda();
    
    System.out.println();
    System.out.println("Nilai B");
    System.out.println("ceil: " + Math.ceil(b));
    System.out.println("floor: " + Math.floor(b));
    System.out.println("round: " + Math.round(b));
    System.out.println();
    
    tanda();
    }
    static void tanda(){
         System.out.println("============================");  
       }           
    public static void main(String[] args) {
      //  Scanner in = new Scanner(System.in);
        //System.out.print("masukkan bil desimal: ");
      //  double desim = in.nextDouble();
        profil("faraa", 189.56, 99.45);
        
    }
    
}
