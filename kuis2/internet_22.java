package kuis2;

import java.util.Scanner;

public class internet_22 {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        Scanner zerS = new Scanner(System.in);

        int pelanggan = 0, totgagal = 0;

        while (true) {
            int kec = 5, kecUji = 0, totUji = 0, gagal = 0, berhasil = 0;
            
            System.out.print("Masukkan nama pelanggan : ");
            String nama = zerS.nextLine();
            
            for (int i = 1; i <= kec; i++) {
                do {
                    System.out.print("Kecepatan uji " + i + " : ");
                    kecUji = zer.nextInt();
                    if (kecUji < 0) {
                        System.out.println("data tidak valid, ulangi!");
                    }
                    if (kecUji == 0) {
                        gagal ++;
                    } else {
                        berhasil++;
                    }
                } while (kecUji < 0);
                totUji += kecUji;  
            }
            System.out.println("Uji gagal : " + gagal);
            
            double rata = 0;
            rata = (double) totUji/berhasil;
            System.out.println("Rata rata : " + rata);
            totgagal += gagal;

        if (rata >= 20) {
            System.out.println("Status : LAYAK");
        } else {
            System.out.println("Status : TIDAK LAYAK");
        }
        System.out.print("Tambah pelanggan? (y/t) : ");
        String tambah = zerS.nextLine();
        pelanggan ++;
        System.out.println();

        if (tambah.equalsIgnoreCase("t")) {
            break;
        }

        }
        System.out.println("=================================");
        System.out.println("Jumlah pelanggan : " + pelanggan);
        System.out.println("Jumlah tidak layak : " + totgagal);
    }
}
