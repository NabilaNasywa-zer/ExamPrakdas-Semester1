
package uas;

import java.util.Scanner;

public class penjualanToko {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);

        System.out.print("Masukkan jumlah karyawan : ");
        int n = zer.nextInt();

        int[][] penjualanToko = new int[n][5];
        int tertinggi = 0, terendah = 0;
        String nama;

        for (int i = 0; i < penjualanToko.length; i++) {
            zer.nextLine();
            System.out.print("Masukkan nama karyawan : ");
            nama = zer.nextLine();

            int total = 0;

            for (int j = 0; j < penjualanToko[i].length; j++) {
                System.out.print("Masukkan jumlah penjualan hari " + (j + 1) + " : ");
                penjualanToko[i][j] = zer.nextInt();

                total += penjualanToko[i][j];

                if (i == 0 && j == 0) {
                    tertinggi = penjualanToko[i][j];
                    terendah = penjualanToko[i][j];
                }

                if (penjualanToko[i][j] < terendah) {
                    terendah = penjualanToko[i][j];
                }

                if (penjualanToko[i][j] > tertinggi) {
                    tertinggi = penjualanToko[i][j];
                }
            }

            System.out.println("Total penjualan karyawan " + nama + " : " + total);
            System.out.println();
        }

        System.out.println("Penjualan tertinggi : " + tertinggi);
        System.out.println("Penjualan terendah : " + terendah);

        for (int i = 0; i < penjualanToko.length; i++) {
            int totall = hitungTotal(penjualanToko, i);
            String bonusnya = tentukanBonus(totall);

            System.out.println("Total penjualan karyawan ke-" + (i + 1) + " : " + totall);
            System.out.println("Status bonus : " + bonusnya);
        }
    }

    static int hitungTotal(int[][] penjualanToko, int baris) {
        int keseluruhan = 0;

        for (int i = 0; i < penjualanToko[baris].length; i++) {
            keseluruhan += penjualanToko[baris][i];
        }

        return keseluruhan;
    }

    static String tentukanBonus(int hitungTotal) {
        String bonus;

        if (hitungTotal > 100) {
            bonus = "BONUS";
        } else {
            bonus = "TIDAK BONUS";
        }

        return bonus;
    }
}
