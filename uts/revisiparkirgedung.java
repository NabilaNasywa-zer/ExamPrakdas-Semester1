package uts;
//tarif per jam kode 1 motor = 2000 + (22 mod 4 ) * 500 = 3000
//tarif per jam kode 2 mobil = 5000 + (22 mod 4 ) * 500 = 6000
//tarif per jam kode 3 Truk = 10000 + (22 mod 4 ) * 500 = 11000
//B = banyak jam pertama yang dikenai harga penuh = 2 + (22 mod 3) = 3
//S = batas syarat tambahan (jam) = 6 + (22 mod 4 ) = 8
import java.util.Scanner;

public class revisiparkirgedung {
    public static void main(String[] args) {

        Scanner zer = new Scanner(System.in);

        System.out.println("===PARKIR===");
        System.out.println("1. Motor\n2. Mobil\n3. Truk");
        System.out.print("Masukkan kode kendaraan : ");
        int kode =  zer.nextInt();

        System.out.print("Masukkan lama parkir: ");
        int lamaParkir = zer.nextInt();

        int tarif = 0;


        if (lamaParkir>=1 && lamaParkir<=24) { 
            switch (kode) {
                case 1:
                    System.out.println("Layanan : Motor");
                    tarif = 3000;
                    break;
                    
                case 2:
                    System.out.println("layanan : Mobil");
                    tarif = 6000;
                    break;
                        
                case 3:
                    System.out.println("Layanan : Truk");          
                    tarif = 11000;
                   break;
                            
                 default:
                     System.out.println("Kode tidak dikenal");
                    break;
                    }
                            
        } else {
            System.out.println("Input tidak valid");
        }
         System.out.println("Tarif dasar : Rp. " + tarif); 

        System.out.print("Apakah hari libur?: ");
        boolean harilibur = zer.nextBoolean();

        int tambahan = 0;
        if (harilibur) {
            if (lamaParkir>6) {
                tambahan = (10/100*tarif)  + (lamaParkir-6)*1000;
                System.out.println("Tambahan : " + tambahan);      
            } else {
                System.out.println("Tambahan : " + tambahan);
            }
        } else if (lamaParkir>6){
            tambahan = (lamaParkir-6)*1000;
        } else {
            System.out.println("Tidak ada tambahan");
        }
        int totalBayar = tarif * lamaParkir + tambahan; 
        System.out.println("Total bayar : Rp. " + totalBayar);
    }
}
