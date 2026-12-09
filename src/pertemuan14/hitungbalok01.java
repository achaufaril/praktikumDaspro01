package pertemuan14;

import java.util.Scanner;

public class hitungbalok01 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luas = 2 * (hitungLuas(p, l)
                        + hitungLuas(p, t)
                        + hitungLuas(l, t));

        return luas;
    }

    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        int p, l, t, L, vol;

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n=== BALOK KE-" + i + " ===");
            System.out.println("Masukkan panjang");
            p = aufaril.nextInt();

            System.out.println("Masukkan lebar");
            l = aufaril.nextInt();

            System.out.println("Masukan tinggi");
            t = aufaril.nextInt();

            L = p * l;
            System.out.println("Luas persegi panjang adalah " + L);
            vol = hitungVolume(t, p, l);
            System.out.println("Volume balok adalah " + vol);
        }
        aufaril.close();
    }
}
