public class Hari99 {

    static void cetakPrima(int angka, int n) {
        if (angka > n) return;
        boolean prima = angka >= 2;
        for (int i = 2; i < angka; i++) {  
            if (angka % i == 0) {
                prima = false;
                break;
            }
        }
        if (prima) System.out.print(angka + " ");
        cetakPrima(angka + 1, n);          
    }
    public static void main(String[] args) {
        cetakPrima(1, 20);                  
    }
}
