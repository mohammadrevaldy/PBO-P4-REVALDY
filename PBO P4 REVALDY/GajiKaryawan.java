
package PBO_4_REVALDY;

import java.util.Scanner;

public class GajiKaryawan {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan NIK: ");
        String nik = input.nextLine();
        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan kode golongan (1-4): ");
        int kode = input.nextInt();
        System.out.print("Masukkan jumlah anak: ");
        int anak = input.nextInt();

        double gajiPokok = 0;
        switch (kode) {
            case 1 -> gajiPokok = 1200000;
            case 2 -> gajiPokok = 1500000;
            case 3 -> gajiPokok = 1750000;
            case 4 -> gajiPokok = 2000000;
            default -> System.out.println("Kode tidak valid!");
        }

        // Perhitungan tunjangan
        double tunjanganPasangan = 0.10 * gajiPokok;
        double tunjanganAnak = anak * (0.05 * gajiPokok);
        double gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;

        System.out.println("\n=== RINCIAN GAJI KARYAWAN ===");
        System.out.println("NIK           : " + nik);
        System.out.println("Nama          : " + nama);
        System.out.println("Golongan      : " + kode);
        System.out.println("Gaji Pokok    : Rp" + gajiPokok);
        System.out.println("Tunj. Pasangan: Rp" + tunjanganPasangan);
        System.out.println("Tunj. Anak    : Rp" + tunjanganAnak);
        System.out.println("-----------------------------");
        System.out.println("Gaji Bersih   : Rp" + gajiBersih);
    }
}


