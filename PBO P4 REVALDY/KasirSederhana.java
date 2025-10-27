
package PBO_4_REVALDY;

    import java.util.Scanner;
public class KasirSederhana {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Program Kasir Sederhana ===");
        System.out.print("Apakah memiliki kartu member? (y/n): ");
        char member = input.next().charAt(0);
        
        System.out.print("Masukkan total belanja (Rp): ");
        double totalBelanja = input.nextDouble();
        
        double diskon = 0;
        
        if (member == 'y' || member == 'Y') {
            if (totalBelanja > 500000) {
                diskon = 50000;
            } else if (totalBelanja > 100000) {
                diskon = 15000;
            }
        } else { // Tidak punya kartu member
            if (totalBelanja > 100000) {
                diskon = 10000;
            }
        }
        
        double totalBayar = totalBelanja - diskon;
        
        System.out.print("Masukkan jumlah uang yang dibayarkan (Rp): ");
        double uangBayar = input.nextDouble();
        
        double kembalian = uangBayar - totalBayar;
        
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Total Belanja : Rp" + totalBelanja);
        System.out.println("Diskon        : Rp" + diskon);
        System.out.println("Total Bayar   : Rp" + totalBayar);
        System.out.println("Uang Bayar    : Rp" + uangBayar);
        System.out.println("Kembalian     : Rp" + kembalian);
        System.out.println("==========================");
        
        if (kembalian < 0) {
            System.out.println("⚠️ Uang anda kurang Rp" + Math.abs(kembalian));
        } else {
            System.out.println("Terima kasih telah berbelanja!");
        }
    }
}
