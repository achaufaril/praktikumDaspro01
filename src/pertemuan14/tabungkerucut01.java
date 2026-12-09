package pertemuan14;

import java.util.Scanner;

public class tabungkerucut01 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {

        Scanner aufaril = new Scanner(System.in);

        int pilihan;
        double r, t;

        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");

            System.out.print("Pilih menu: ");
            pilihan = aufaril.nextInt();

            if (pilihan == 1) {

                System.out.print("Masukkan jari-jari: ");
                r = aufaril.nextDouble();

                System.out.println("Luas Lingkaran = "
                        + luasLingkaran(r));

            } else if (pilihan == 2) {

                System.out.print("Masukkan jari-jari: ");
                r = aufaril.nextDouble();

                System.out.print("Masukkan tinggi: ");
                t = aufaril.nextDouble();

                System.out.println("Volume Tabung = "
                        + volumeTabung(r, t));

            } else if (pilihan == 3) {

                System.out.print("Masukkan jari-jari: ");
                r = aufaril.nextDouble();

                System.out.print("Masukkan tinggi: ");
                t = aufaril.nextDouble();

                System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r, t));

            } else if (pilihan == 4) {

                System.out.print("Masukkan jari-jari: ");
                r = aufaril.nextDouble();

                System.out.print("Masukkan tinggi: ");
                t = aufaril.nextDouble();

                System.out.println("Volume Kerucut = " + volumeKerucut(r, t));

            } else if (pilihan == 0) {

                System.out.println("Program selesai. Terima kasih!");

            } else {

                System.out.println("Pilihan tidak tersedia!");

            }

        } while (pilihan != 0);

        aufaril.close();
    }
}

