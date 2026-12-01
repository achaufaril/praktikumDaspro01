package pertemuan13;

import java.util.Scanner;

public class Bioskopwithscanner01 {
    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

         while (true) {
            System.out.print("Masukkan nama: ");
            nama = aufaril.nextLine();
            System.out.print("Masukkan baris: ");
            baris = aufaril.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = aufaril.nextInt();
            aufaril.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = aufaril.nextLine();
 
            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }   
    }
}

