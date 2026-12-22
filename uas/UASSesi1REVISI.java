package uas;

public class UASSesi1REVISI {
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
        for (String c : cabang) {
            System.out.printf("%-12s", c);
        }
        System.out.println();
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%-16s", menu[i]);
            for (int j = 0; j < cabang.length; j++) {
                System.out.printf("%-12d", penjualan[i][j]);
            }
            System.out.println();
        }
    }

    static int hitungTotalKeuntungan(int penjualan[][], int untungPerPorsi[], String menu[], String[] cabang) {
        int[] untungCabang = new int[cabang.length];
        int totalUntung = 0;

        System.out.println("KEUNTUNGAN PER MENU");
        for (int i = 0; i < penjualan.length; i++) {
            int untungMenu = 0;
            for (int j = 0; j < penjualan[i].length; j++) {
                int u = penjualan[i][j] * untungPerPorsi[i];
                untungMenu += u;
                untungCabang[j] += u;
            }
            System.out.println(menu[i] + " : " + untungMenu);
            totalUntung += untungMenu;
        }

        System.out.println();
        System.out.println("KEUNTUNGAN PER CABANG");
        for (int j = 0; j < cabang.length; j++) {
            System.out.println(cabang[j] + " : " + untungCabang[j]);
        }

        return totalUntung;
    }

    public static void main(String[] args) {
        tampilPenjualan();
        System.out.println();
        int total = hitungTotalKeuntungan(penjualan, untungPerPorsi, menu, cabang);
        System.out.println("\nTOTAL KEUNTUNGAN : " + total);
    }
}
