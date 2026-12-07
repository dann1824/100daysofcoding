public class Hari97 {
    static void hitungMundur(int n) {
        if (n == 0) {                
            System.out.println("Selesai!");
            return;
        }
        System.out.println(n);
        hitungMundur(n - 1); // << ini rekrusif nya
    }
    public static void main(String[] args) {
        hitungMundur(5);
    }
}
