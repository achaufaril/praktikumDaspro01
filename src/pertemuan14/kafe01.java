package pertemuan14;

import java.util.Scanner;

public class kafe01 {
    public static void Menu(String namaPelanggan, boolean isMember,int jamKunjung) {
        System.out.println("\nSelamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga01(int pilihanMenu, int banyakItem){
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        // bagian A.
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = total * 50 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }
        // bagian B.
        if (isMember) {
            diskon += total * 10 / 100;
        }
        return diskon;
    }
    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        boolean isMember = true;
        Menu("Andi", true, 15);
        int totalBayar = 0;
        String tambah = null;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = aufaril.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = aufaril.nextInt();

            int harga = hitungTotalHarga01(pilihanMenu, banyakItem);
            totalBayar += harga;

            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            tambah = aufaril.next();

        } while (tambah.equalsIgnoreCase("y"));
        // bagian C.
        System.out.println("\nTotal harga untuk pesanan Anda: Rp " + totalBayar);

        System.out.print("Masukkan kode promo: ");
        String kodePromo = aufaril.next();

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalHarusDibayar = totalBayar - diskon;

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga : Rp " + totalBayar);
        System.out.println("Besar diskon: Rp " + diskon);
        System.out.println("Total bayar : Rp " + totalHarusDibayar);
        aufaril.close();
       
    }
}
    

