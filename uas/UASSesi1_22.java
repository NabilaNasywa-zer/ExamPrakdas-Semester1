package uas;
public class UASSesi1_22{
    static String[] menu = { "Mie Goreng", "Nasi Goreng", "Es Teler", "Es Teh Manis", "Kentang Goreng" };
    static String[] cabang = { "Cabang A", "Cabang B", "Cabang C", "Cabang D" };
    static int[][] penjualan = {
            { 29, 30, 29, 28 },
            { 40, 30, 30, 25 },
            { 30, 29, 28, 27 },
            { 30, 30, 30, 30 },
            { 29, 29, 28, 27 }
    };
    static int[] untungPerPorsi = { 2500, 3000, 2000, 1000, 1500 };

    static void tampilPenjualan() {
        System.out.println("DAFTAR PENJUALAN");
        System.out.printf("%-16s", "");
        for (String c : cabang){
            System.out.printf("%-12s", c);
        }
        System.out.println();
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%-16s", menu[i]);
            for (int j = 0; j < cabang.length; j++){
                System.out.printf("%-12d", penjualan[i][j]);
            }
            System.out.println();
        }
    }

    static int hitungTotalKeuntungan(int penjualan[], int untungPerPorsi[], int cabang[], int menu[]) {
        int total = 0, keuntungan = 0;
        for (int i = 0; i < penjualan.length; i++) {
            total += untungPerPorsi[i];
            keuntungan = untungPerPorsi[menu[i]] * penjualan[i];
        }

        return keuntungan;
    }

    public static void main(String[] args) {
        tampilPenjualan();

        
        System.out.println();
        System.out.println("TOTAL KEUNTUNGAN");
        for (int i = 0; i < cabang.length; i++) {
            System.out.println(cabang[i] + ": ");
            for (int j = 0; j < untungPerPorsi.length; j++) {
                int total = hitungTotalKeuntungan(untungPerPorsi, untungPerPorsi, untungPerPorsi, untungPerPorsi);
                System.out.println(total);
            }
        }

    }

}
