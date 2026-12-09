package pertemuan14;

import java.util.Scanner;

public class rekaplaundry01 {
    static void inputData(Scanner input, String[] namaLayanan, double[] harga, int[][] data) {
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = input.nextLine();

            System.out.print("Masukkan harga per kg: Rp");
            harga[i] = input.nextDouble();

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
            input.nextLine();
            System.out.println();
        }
    }

    static void tampilData(String[] namaLayanan, double[] harga, int[][] data) {
        System.out.println("\n---------- REKAP DATA LAUNDRY ----------");
        System.out.printf("%-18s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-10s", "Hari-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%-10.0f", namaLayanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idLayanan) {
        int total = 0;
        for (int j = 0; j < data[idLayanan].length; j++) {
            total += data[idLayanan][j];
        }
        return total;
    }

    static void layananTerbanyak(String[] namaLayanan, int[][] data) {
        int indeksTerbesar = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + namaLayanan[indeksTerbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeksHariTerbesar = 0;
        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            int totalTerbesar = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
                totalTerbesar += data[i][indeksHariTerbesar];
            }
            if (totalHari > totalTerbesar) {
                indeksHariTerbesar = j;
            }
        }
        return indeksHariTerbesar;
    }

    static void hitungPendapatan(String[] namaLayanan, double[] harga, int[][] data) {
        double totalPendapatan = 0;
        System.out.println("\n---------- PENDAPATAN LAUNDRY ----------");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(namaLayanan[i] + " = Rp" + String.format("%,.0f", pendapatan));
        }
        System.out.println("----------------------------------------");
        System.out.println("Total Pendapatan = Rp" + String.format("%,.0f", totalPendapatan));
    }

    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        int jumlahLayanan;
        int jumlahHari;

        System.out.print("Masukkan jumlah layanan: ");
        jumlahLayanan = aufaril.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        jumlahHari = aufaril.nextInt();

        aufaril.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0!");
        } else {
            String[] namaLayanan = new String[jumlahLayanan];
            double[] harga = new double[jumlahLayanan];
            int[][] data = new int[jumlahLayanan][jumlahHari];

            inputData(aufaril, namaLayanan, harga, data);
            tampilData(namaLayanan, harga, data);

            System.out.println("\n---------- TOTAL CUCIAN ----------");
            for (int i = 0; i < jumlahLayanan; i++) {
                System.out.println(namaLayanan[i] + " = " + totalPerLayanan(data, i) + " kg");
            }

            layananTerbanyak(namaLayanan, data);

            int hari = hariTersibuk(data);
            System.out.println("\nHari paling sibuk adalah Hari ke-" + (hari + 1));

            hitungPendapatan(namaLayanan, harga, data);
        }

        aufaril.close();
    }
}

