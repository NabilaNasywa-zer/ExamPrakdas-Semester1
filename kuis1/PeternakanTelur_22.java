package kuis1;

public class PeternakanTelur_22 {
    public static void main(String[] args) {
        int rataRataTelur = 25, tray = 30, rataRataBerat=62, totaltelur, blokKandang = 4, jmlTray, sisaTelur;
        double beratTotal;

        totaltelur = blokKandang * rataRataTelur;
        System.out.println("Total Telur yang dihasilkan: " + totaltelur);

        jmlTray = totaltelur/tray;
        System.out.println("Jumlah Tray: " + jmlTray);

        sisaTelur = totaltelur - tray * jmlTray;
        System.out.println("Telur eceran: "+ sisaTelur);

        beratTotal = rataRataBerat * totaltelur;
        System.out.println("Berat total (kg): " + beratTotal + "kg");
    }    
}
