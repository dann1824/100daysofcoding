public class Hari98fib {
    static int fib(int n) {
        if (n <= 1) return n;            
        return fib(n - 1) + fib(n - 2); 
    }
    static void cetakDeret(int i, int n) {
        if (i == n) return;             
        System.out.print(fib(i) + " ");
        cetakDeret(i + 1, n);            
    }
    public static void main(String[] args) {
        int n = 7;
        cetakDeret(0, n);                
    }
}
