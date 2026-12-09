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

    public static void main(String[] args) {
        Scanner aufaril = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = aufaril.nextInt();

        System.out.println("Masukkan lebar");
        l = aufaril.nextInt();

        System.out.println("Masukan tinggi");
        t = aufaril.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        aufaril.close();
    }
}
