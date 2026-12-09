package pertemuan14;

import java.util.Scanner;

public class kafe01 {
    static void daftarPengujung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
    String[] tamu = {"Ali", "Budi", "Citra"};
    daftarPengujung(tamu);
    }
}
    

