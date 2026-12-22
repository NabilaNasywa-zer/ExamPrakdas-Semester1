package uas;

import java.util.Scanner;

public class toko {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);

        System.out.print("Masukkan jumlah cabang : ");
        int cabang = zer.nextInt();

        System.out.print("Nama kota : ");

        int penjualan[][] = new int[cabang][6];
        String nama[] = new String[cabang];


        for (int i = 0; i < penjualan.length; i++) {
            System.out.print("Masukkan nama kota : ");
            nama[i] = zer.nextLine();
            for (int j = 0; j < penjualan[i].length; j++) {
                do {
                    System.out.print("Masukkan jumlah penjualan (0-500) " + (j + 1) + " : ");
                    penjualan[i][j] = zer.nextInt();
                    if (penjualan[i][j] < 0  || penjualan[i][j] > 500) {
                        System.out.println("Rntak barang tidak valid. Silahkan input ulang!");
                    }
                } while (penjualan[i][j] < 0  || penjualan[i][j] > 500);
            }
        }
        
        for (int i = 0; i < cabang; i++) {
            int terndah = cariPenjualanTerendah(penjualan[i]);
            int total = hitungTotal(penjualan[i]);
            String status = tentukanStatus(total);

            System.out.println("Cabang " + nama[i]);
            System.out.println("Terendah : " + terndah);
            System.out.println("Total : " + total);
            System.out.println("Status : " + status);
        }
    }

    static int cariPenjualanTerendah(int penjualan[]) {
        int terendah = 0;
    
        for (int i = 0; i < penjualan.length; i++) {
                if (terendah > penjualan[i]) {
                    terendah = penjualan[i];
                }
        }
        return terendah;
    }

    static int hitungTotal (int penjualan[]) {
        int total = 0;
        for (int i = 0; i < penjualan.length; i++) {
            total += penjualan[i];
        }
        return total;
    }

    static String tentukanStatus (int total) {
        String status;
        if (total > 600) {
            status = "TARGET TERCAPAI";
        } else {
            status = "TARGET BELUM TERCAPAI";
        }
        return status;
    }
}

//Data satu cabang	int[]	penjualan[i]
//Data semua cabang	int[][]	penjualan
