package pertemuan14;

import java.util.Scanner;

public class kafe01 {
   static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);
        System.out.println("\n=== TOTAL BELANJA ===");
        System.out.println("1 barang: Rp" + hitungTotalBelanja(10000));
        System.out.println("3 barang: Rp" + hitungTotalBelanja(10000, 15000, 20000));
        System.out.println("5 barang: Rp" + hitungTotalBelanja(10000, 15000, 20000, 12000, 8000));
    }
}
    

