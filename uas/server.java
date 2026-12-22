package uas;

import java.util.Scanner;

public class server {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);

        int[] suhu = new int[7];
        int error = 0, total = 0;

        for (int i = 0; i < suhu.length; i++) {
            System.out.print("Masukkan suhu hari ke " + (i + 1) + " : ");
            suhu[i] = zer.nextInt();
            if (suhu[i] <= -1) {
                error++;
            } 
           if (suhu[i] > -1) {
             total += suhu[i]; 
           }
        }

        double rata = hitungRata(suhu, error, total);
        int tertinggi = tertinggi(suhu);
        String status = tentukanStatus(rata);

        System.out.println("Sensor error : " + error);
        System.out.println("Rata rata suhu : " + rata);
        System.out.println("Suhu tertinggi : " + tertinggi);
        System.out.println("Status suhu : " + status);

    }

    static double hitungRata(int[]suhu, int error, int total) {
        double rata = 0;
        int berhasil = suhu.length - error;
        if (berhasil == 0) {
            rata = 0;
        } else {
            rata = (double)total/berhasil;
        }
        return rata;
    }

    static int tertinggi(int[] suhu) {
        int tinggi = 0;
        for (int i = 0; i < suhu.length; i++) {
            if (tinggi < suhu[i]) {
                tinggi = suhu[i];
            }
        }
        return tinggi;
    }

    static String tentukanStatus(double rata) {
        String status;
        if (rata <= 27) {
            status = "AMAN";
        } else {
            status = "BAHAYA";
        }
        return status;
    }
}

