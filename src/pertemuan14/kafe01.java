package pertemuan14;

import java.util.Scanner;

public class kafe01 {
   static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) {
        System.out.println("Nomor meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);
    }
}
    

