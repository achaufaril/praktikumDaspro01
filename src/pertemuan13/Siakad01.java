package pertemuan13;

import java.util.Scanner;

public class Siakad01 {
    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
       
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = aufaril.nextInt();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMatkul = aufaril.nextInt();

        int[][] nilai = new int [jumlahMahasiswa][jumlahMatkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = aufaril.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        System.out.println("\n====================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
        aufaril.close();
    }
}
    
