package uas;

import java.util.Scanner;

public class ujian {
    static double hitungNA(double rataTugas, double kuis, double uts, double uas) {
        double nA = 0.2 * rataTugas + 0.15 * kuis + 0.3 * uts + 0.35 * uas;
        return nA;
    }

    static String tentukanStatus(double nA) {
        String status;
        if (nA >= 60) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        double tugas = 0, kuis = 0, uts = 0, uas = 0, totalTugas = 0, rataTugas = 0;
        String nama, lagi;

        do {
        System.out.print("Masukkan nama : ");
        nama = zer.nextLine();

        for (int i = 0; i < 5; i++) {

            do {
                System.out.print("Masukkan nilai tugas " + (i + 1) + " : ");
                tugas = zer.nextDouble();
                if (tugas < 0 || tugas > 100) {
                    System.out.println("nilai tidak valid, ulangi input");
                }

            } while (tugas < 0 || tugas > 100);
            totalTugas += tugas;
            rataTugas = totalTugas/5;
            totalTugas = 0;
        }

        do {
            System.out.print("Masukkan nilai kuis : ");
            kuis = zer.nextDouble();
            if (kuis < 0 || kuis > 100) {
                System.out.println("nilai tidak valid, ulangi input");
            }
        } while (kuis < 0 || kuis > 100);

        do {
            System.out.print("Masukkan nilai UTS : ");
            uts = zer.nextDouble();
            if (uts < 0 || uts > 100) {
                System.out.println("nilai tidak valid, ulangi input");
            }
        } while (uts < 0 || uts > 100);

        do {
            System.out.print("Masukkan nilai UAS : ");
            uas = zer.nextDouble();
            if (uas < 0 || uas > 100) {
                System.out.println("nilai tidak valid, ulangi input");
            }
        } while (uas < 0 || uas > 100);

        double na = hitungNA(rataTugas, kuis, uts, uas) ;
        String status = tentukanStatus(na);
        System.out.println("===================================="); 
        System.out.println("Nama : " + nama);
        System.out.println("Nilai Akhir : " + na);
        System.out.println("Status : " + status);

        zer.nextLine();

        System.out.println();
        System.out.print("Input lagi? (y/t) : ");
        lagi = zer.nextLine();

        } while (lagi.equalsIgnoreCase("y"));
    }
}
