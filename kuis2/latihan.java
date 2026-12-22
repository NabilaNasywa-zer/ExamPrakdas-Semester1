package kuis2;

import java.util.Scanner;

public class latihan {
    public static void main(String[] args) {
        Scanner zer = new Scanner(System.in);
        Scanner zerS = new Scanner(System.in);

        
      while (true) {
          int mhs;
          do {
              System.out.print("Masukkan jumlah mahasiswa: ");
              mhs = zer.nextInt();
              if (mhs<1) {
                  System.out.println("Jumlah Mahasiswa minimal 1");
                }
            } while (mhs < 1);
            
            int nilai = 0 , totNilai = 0, lulus = 0, tdkLulus = 0;
            double rata = 0;
            int tertinggi = 0, terendah = 100;
            for (int i = 1; i <= mhs; i++) {
                do {
                    System.out.print("Input nulai mahasiswa " + i + ": ");
                    nilai = zer.nextInt();
                    if (nilai < 0 || nilai > 100) {
                        System.out.println("Rentang nilai 0 - 100");
                    }
                } while (nilai < 0 || nilai > 100);
                totNilai+=nilai;

                if (nilai > tertinggi) {
                    tertinggi = nilai;
                }
                if (nilai < terendah) {
                    terendah = nilai;
                }
                if (nilai >= 60) {
                    lulus++;
                } else {
                    tdkLulus++;
                }
            }
            rata = (double)totNilai/mhs;
            System.out.println("Tertinggi : " + tertinggi);
            System.out.println("Terendah : " + terendah);
            System.out.println("Lulus : " + lulus);
            System.out.println("Tidak lulus : " + tdkLulus);
            System.out.println("Rata - rata : " + rata);

            
            System.out.print("Rekap nilai lain? (y/t) : ");
            String rekap = zerS.nextLine();
            if (rekap.equalsIgnoreCase("t")) {
              break;
            }
            System.out.println("===================");
         
        }
    }
}
