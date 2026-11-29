public class Hari89{
static int hargaTotal(int harga, int jumlah) {
    return harga * jumlah;
}
public static void main(String[] args) {
    int pensil = hargaTotal(2000, 3);  
    int buku = hargaTotal(5000, 2);   

    int semua = pensil + buku;       
    System.out.println("Total bayar: " + semua);
    
    /**int diskon = semua - 5000;
    System.out.println("diskon nya: " + diskon);
    */
}
}
