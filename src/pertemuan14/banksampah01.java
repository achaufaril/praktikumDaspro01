package pertemuan14;

import java.util.Scanner;

public class banksampah01 {
    static Scanner aufaril = new Scanner(System.in);

    static double[] inputSetoran(int n) {

        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah "
                    + (i + 1) + " (kg): ");
            setoran[i] = aufaril.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {

        System.out.println("\n=== DATA SETORAN NASABAH ===");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1)
                    + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {

        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }

        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {

        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {

        int indeksTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {

            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }

        return indeksTerbesar;
    }

    public static void main(String[] args) {

        int n;
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        n = aufaril.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0!");

        } else {

            double[] setoran = inputSetoran(n);

            tampilSetoran(setoran);

            double total = totalSetoran(setoran);

            System.out.println("\nTotal berat seluruh setoran = " + total + " kg");

            System.out.println("\n=== SALDO NASABAH ===");

            for (int i = 0; i < setoran.length; i++) {

                double saldo = hitungSaldo(setoran[i], hargaPerKg);

                System.out.println("Saldo Nasabah " + (i + 1) + " = Rp" + String.format("%,.0f", saldo));
            }

            int terbesar = nasabahTerbanyak(setoran);

            System.out.println("\nNasabah dengan setoran terbesar adalah " + "Nasabah " + (terbesar + 1));

            System.out.println("Berat setoran terbesar = " + setoran[terbesar] + " kg");
        }

        aufaril.close();
    }
}

