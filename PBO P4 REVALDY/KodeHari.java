
package PBO_4_REVALDY;

    import java.util.Scanner;
public class KodeHari {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan kode hari (1-7): ");
        int kode = input.nextInt();

        String hari;
        switch (kode) {
            case 1 -> hari = "Senin";
            case 2 -> hari = "Selasa";
            case 3 -> hari = "Rabu";
            case 4 -> hari = "Kamis";
            case 5 -> hari = "Jumat";
            case 6 -> hari = "Sabtu";
            case 7 -> hari = "Minggu";
            default -> hari = "Kode tidak valid";
        }
        System.out.println("Nama hari: " + hari);
    }
}


