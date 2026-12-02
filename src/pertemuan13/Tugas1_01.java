package pertemuan13;

import java.util.Scanner;

public class Tugas1_01 {
     public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        int[][] survei = new int[10][6];

        int totalKeseluruhan = 0;

        System.out.println("=== INPUT DATA SURVEI ===");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < 6; j++) {
                do {
                    System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    survei[i][j] = aufaril.nextInt();

                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Masukkan nilai antara 1-5!");
                    }

                } while (survei[i][j] < 1 || survei[i][j] > 5);

                totalKeseluruhan += survei[i][j];
            }
        }
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < 10; i++) {
            int totalResponden = 0;

            for (int j = 0; j < 6; j++) {
                totalResponden += survei[i][j];
            }

            double rataResponden = (double) totalResponden / 6;

            System.out.println("Responden ke-" + (i + 1)
                    + " : " + rataResponden);
        }
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < 6; j++) {
            int totalPertanyaan = 0;

            for (int i = 0; i < 10; i++) {
                totalPertanyaan += survei[i][j];
            }

            double rataPertanyaan = (double) totalPertanyaan / 10;

            System.out.println("Pertanyaan ke-" + (j + 1) + " : " + rataPertanyaan);
        }
        double rataKeseluruhan = (double) totalKeseluruhan / 60;

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata seluruh survei : " + rataKeseluruhan);

        aufaril.close();
    }
    
}
