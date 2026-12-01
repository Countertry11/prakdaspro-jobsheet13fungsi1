import java.util.Scanner;

public class hitungbloktanpafungsi_03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t;

        System.out.println("=== Balok ke-1 ===");
        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();
        System.out.println("Luas Permukaan Balok adalah " + 2 * ((p * l) + (p * t) + (l * t)));
        System.out.println("Volume Balok adalah " + (p * l) * t);

        System.out.println("=== Balok ke-2 ===");
        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();
        System.out.println("Luas Permukaan Balok adalah " + 2 * ((p * l) + (p * t) + (l * t)));
        System.out.println("Volume Balok adalah " + (p * l) * t);

        System.out.println("=== Balok ke-3 ===");
        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();
        System.out.println("Luas Permukaan Balok adalah " + 2 * ((p * l) + (p * t) + (l * t)));
        System.out.println("Volume Balok adalah " + (p * l) * t);

        input.close();
    }
}