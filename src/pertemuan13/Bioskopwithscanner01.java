package pertemuan13;

import java.util.Scanner;

public class Bioskopwithscanner01 {
    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

         while (true) {
           System.out.println("\n----- MENU BIOSKOP -----");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = aufaril.nextInt();
            aufaril.nextLine();

            if (menu == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = aufaril.nextLine();

                    System.out.print("Masukkan baris: ");
                    baris = aufaril.nextInt();

                    System.out.print("Masukkan kolom: ");
                    kolom = aufaril.nextInt();
                    aufaril.nextLine();

                    if (baris >= 1 && baris <= 4 &&
                        kolom >= 1 && kolom <= 2) {

                        if (penonton[baris - 1][kolom - 1] == null) {

                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("Data penonton berhasil disimpan!");

                        } else {
                            System.out.println("Maaf, kursi sudah terisi penonton lain!");
                            continue;
                        }

                    } else {
                        System.out.println("Nomor baris atau kolom tidak tersedia!");
                        continue;
                    }
                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = aufaril.nextLine();

                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\n--- DAFTAR PENONTON ---");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("[Kosong]\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Program selesai.");
                break;
            } else {
                System.out.println("Pilihan tidak tersedia!");
            }
        }
        aufaril.close();
    }
}

