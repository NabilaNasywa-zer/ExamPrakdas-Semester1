package kuis2;
import java.util.Scanner;

public class claude {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        Scanner zerS = new Scanner(System.in);

        while (true) {
            int aktif = 0, non = 0;
            int n, tertinggi = 0, terendah = 500;
            System.out.print("Masukkan nama pengecek : ");
            String nama = zer.nextLine();
            do {
                System.out.print("Masukkan jumlah anggota : ");
                n = zer.nextInt();
                if (n < 1) {
                    System.out.println("Minimal 1");
                }
            } while (n < 1);

            int totSim = 0;
            for (int i = 1; i <= n; i++) {
                int simpanan;
                do {
                    System.out.print("Masukkan jumlah simpanan anggota ke " + i + " (0-500) : ");
                    simpanan = zer.nextInt();
                    if (simpanan < 0 || simpanan > 500) {
                        System.out.println("Rentang 0 - 500");
                    }
                } while (simpanan < 0 || simpanan > 500);
                totSim += simpanan;
                double rata = (double) totSim/n;
                if (simpanan < terendah) {
                    terendah = simpanan;
                }
                if (simpanan > tertinggi) {
                    tertinggi = simpanan;
                }
                if (simpanan >= 50) {
                    aktif ++;
                } else {
                    non++;
                }
            } 
            System.out.println("Nama pengecek : " + nama);
            System.out.println("Total simpanan : " + totSim);
            System.out.println("Terendah : " + terendah);
            System.out.println("Terendah : " + terendah);
            System.out.println("Anggota aktif : " + aktif);
            System.out.println("Anggota tidak aktif : " + non);
            System.out.print("Rekap kelompok lain : ");
            String rekap = zerS.nextLine();
            System.out.println("========================");
            if (rekap.equalsIgnoreCase("t")) {
                break;
            }
        }
    }
}
