import java.util.Scanner;
public class SUSULAN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        
        //POLA SEGITIGA KEBALIK
        /**int n = in.nextInt();
        for (int i = n; i >= 1; i--){
        for (int j = 1; j <= i; j++){
        System.out.print("* ");
        }
         System.out.println(" ");   
        }*/
        
        
        //MENU BERULANG
       /** int n;
        do {
             n = in.nextInt();
            if (n == 1)System.out.println("HALO");
            else if(n==2)System.out.println("BELAJAR JAVA");
                else if(n!=0)System.out.println("PILIHAN TIDAK VALID");
        }while(n!= 0);
            System.out.println("SELESAI");*/
        
        
        //ARRAY TERBALIK
       /** int a = in.nextInt();
        int[] arr = new int[a];
        for (int i = 0; i < a; i++) {
            arr[i] = in.nextInt();
        }
        for (int i = a - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(" ");
            }
        }*/
        
        
        //KELIPATAN M DAN N
      /**  int m = in.nextInt();
        int n = in.nextInt();
        for (int i = m; i<=n; i+=m){
        System.out.print(i);
    
    if (i + m <= n);
    System.out.print(" ");
}*/
        
        
        
     int N = in.nextInt();
        for (int i = 1; i <= N; i++){
            if(i % 3 ==0){
            continue;
        }
        System.out.print(i + " ");
        }  
}
}
