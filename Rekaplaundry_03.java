import java.util.Scanner;

public class Rekaplaundry_03 {

    static void inputData(Scanner sc, String[] layanan, int[] harga, int[][] data) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }
    }

    static void tampilTabel(String[] layanan, int[] harga, int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-10s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-14s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(String[] layanan, int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHari = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxTotal) {
                maxTotal = totalHari;
                idxHari = j;
            }
        }
        return idxHari;
    }

    static void hitungPendapatan(String[] layanan, int[] harga, int[][] data) {
        int totalSemua = 0;
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total pendapatan " + data[0].length + " hari: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        inputData(sc, layanan, harga, data);

        System.out.println("\n=== TABEL REKAP LAUNDRY ===");
        tampilTabel(layanan, harga, data);

        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(layanan, data);

        int h = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (h + 1));

        System.out.println();
        hitungPendapatan(layanan, harga, data);

        sc.close();
    }
}