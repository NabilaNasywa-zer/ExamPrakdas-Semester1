package kuis1;
import java.util.Scanner;

public class PeternakanTelurRevisi {
    public static void main(String[] args) {

        Scanner zer = new Scanner(System.in);

        int jmlAyam, rataRataTelur = 25, tray = 30, rataRataBerat=62, totaltelur, jmlTray, sisaTelur;
        double beratTotal;

        System.out.println("Masukkan Jumlah ayam: ");
        jmlAyam = zer.nextInt();
        
        totaltelur = jmlAyam*rataRataTelur;
        System.out.println("Total Telur: " + totaltelur);

        jmlTray = totaltelur/tray;
        System.out.println("Jumlah Tray: " + jmlTray);

        sisaTelur = totaltelur - jmlTray*tray;
        System.out.println("Sisa telur: " + sisaTelur);

        beratTotal = rataRataBerat * totaltelur;
        System.out.println("Berat total telur: " + beratTotal + "kg");
    }
}
