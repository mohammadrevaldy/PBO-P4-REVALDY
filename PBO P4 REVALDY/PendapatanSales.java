
package PBO_4_REVALDY;

    import java.util.Scanner;
public class PendapatanSales {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Menghitung Pendapatan Salesman ===");
        System.out.print("Masukkan nama salesman: ");
        String nama = input.nextLine();
        System.out.print("Masukkan total penjualan hari ini (Rp): ");
        double penjualan = input.nextDouble();

        double jasa = 0, komisi = 0, totalPendapatan;

        if (penjualan <= 2000000) {
            jasa = 100000;
            komisi = 0.10 * penjualan;
        } else if (penjualan <= 5000000) {
            jasa = 200000;
            komisi = 0.15 * penjualan;
        } else {
            jasa = 300000;
            komisi = 0.20 * penjualan;
        }

        totalPendapatan = jasa + komisi;

        System.out.println("\n=== RINCIAN PENDAPATAN ===");
        System.out.println("Nama Salesman     : " + nama);
        System.out.println("Total Penjualan   : Rp" + penjualan);
        System.out.println("Uang Jasa         : Rp" + jasa);
        System.out.println("Komisi Penjualan  : Rp" + komisi);
        System.out.println("----------------------------");
        System.out.println("Total Pendapatan  : Rp" + totalPendapatan);
    }
}


