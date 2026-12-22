package kuis2;

import java.util.Scanner;

public class sinaukuis2 {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        
        System.out.print("Nama : ");
        String nama = zer.nextLine();

        do {
            System.out.print("Status anggota (y/t) : ");
            String anggota = zer.nextLine();
            if (anggota.equalsIgnoreCase("t")) {
                break;
            }

            int jumlah = 0, harga = 0, jenisB = 0;
            int totalHarga = 0, totJum = 0;

            do {
                System.out.print("Masukkan jumlah jenis barang : ");
                jenisB = zer.nextInt();
                if (jenisB <= 0) {
                    System.out.println("Jumlah jenis barang harus lebih dari 0");
                }
            } while (jenisB <= 0);

            
            for (int i = 1; i <= jenisB; i++) {
                System.out.println("Jenis barang " + i);
                    do {
                        System.out.print("Masukkan harga : ");
                        harga = zer.nextInt();
                        if (harga < 0) {
                            System.out.println("Harga harus lebih dari 0. Input ulang!");
                        }
                        totalHarga += harga;
                    } while (harga < 0);
        
                    do {
                        System.out.print("Masukkan jumlah (1 - 50): ");
                        jumlah = zer.nextInt();
                        if (jumlah < 1 && jumlah > 50) {
                            System.out.println("Jumlah tidak valid. Silahkan input ulang!");
                        }
                        totJum += jumlah;
                    } while (jumlah < 1 && jumlah > 50);
                }
                
                int subtotal = totalHarga * totJum;
                System.out.println("Subtotal : Rp. " + subtotal);
                System.out.println("Total Jumlah : " + totJum);
                int diskon = totJum * totalHarga * 10/100;
                int disTam = 0;
                if (subtotal > 200000) {
                    disTam = diskon * 5/100;    
                } else {
                    disTam = diskon * 0;
                }
                System.out.println("Nama : " + nama);
                int totBayar = 0;
                totBayar = subtotal - disTam;
                System.out.println("Total Bayar : Rp. " + totBayar);

                if (totBayar >= 200000) {
                    System.out.println("Pelanggan besar");
                } else {
                    System.out.println("Pelanggan reguler");
                }

        } while (true);

    }
    
}
