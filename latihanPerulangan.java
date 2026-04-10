import java.util.Scanner;

public class latihanPerulangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input jumlah belanjaan
        System.out.println("ALFADURO");
        System.out.print("Masukkan jumlah barang: ");
        int n = input.nextInt();
        input.nextLine();

        double totalBelanja = 0;

        System.out.println("--- MASUKKAN DATA PENJUALAN ---");

        // looping untuk memasukkan data barang
        for (int i = 1; i <= n; i++) {
            System.out.println("Barang ke-" + i + ":");
            System.out.print("  Nama Barang  : ");
            String nama = input.nextLine();

            System.out.print("  Harga Satuan : Rp. ");
            double harga = input.nextDouble();

            System.out.print("  Jumlah       : ");
            int jumlah = input.nextInt();
            input.nextLine();

            double subtotal = harga * jumlah;
            totalBelanja  += subtotal;

            System.out.println("  ...............................");
            System.out.println("  Subtotal     : Rp. " + subtotal);
        }

        // nota belanja keseluruhan
        System.out.println("========================================");
        System.out.println("  TOTAL BELANJA : Rp. " + totalBelanja);
        System.out.println("========================================");
        System.out.println("   Terima kasih telah berbelanja!      ");
        System.out.println("========================================");

        input.close();
    }
}