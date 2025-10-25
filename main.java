import java.util.Scanner;

public class main {

    static Menu[] daftarMenu = {
        new Menu("Nasi Goreng", 25000, "Makanan"),
        new Menu("Mie Ayam", 20000, "Makanan"),
        new Menu("Ayam Bakar", 30000, "Makanan"),
        new Menu("Soto Betawi", 28000, "Makanan"),
        new Menu("Es Teh Manis", 8000, "Minuman"),
        new Menu("Jus Alpukat", 15000, "Minuman"),
        new Menu("Es Jeruk", 10000, "Minuman"),
        new Menu("Kopi Susu", 18000, "Minuman")
    };

    static Scanner input = new Scanner(System.in);
    static double total = 0;
    static boolean pernahDapatMinumanGratis = false;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Selamat Datang di Kasir Restoran Rasa  ");
        System.out.println("=========================================");

        tampilkanMenu();
        pesanMenu();

        tampilkanStruk();
        System.out.println("\nTerima kasih telah berkunjung!");
    }

    static void tampilkanMenu() {
        System.out.println("\nDaftar Menu Hari Ini:");
        tampilkanItem(0);
    }

    // rekursi menampilkan menu
    static void tampilkanItem(int i) {
        if (i >= daftarMenu.length) return;
        Menu m = daftarMenu[i];
        System.out.printf("%d. %-15s - Rp %.0f (%s)\n", i + 1, m.getNama(), m.getHarga(), m.getKategori());
        tampilkanItem(i + 1);
    }

    // proses pemesanan (rekursi)
    static void pesanMenu() {
        System.out.print("\nPilih nomor menu (1-8): ");
        int pilih = input.nextInt();

        if (pilih < 1 || pilih > 8) {
            System.out.println("Nomor tidak valid. Silakan ulangi!");
            pesanMenu();
            return;
        }

        Menu menu = daftarMenu[pilih - 1];

        System.out.print("Jumlah pesanan: ");
        int jumlah = input.nextInt();

        if (jumlah < 1) {
            System.out.println("Jumlah minimal 1. Silakan ulangi input.");
            pesanMenu();
            return;
        }

        double subtotal = menu.getHarga() * jumlah;
        total += subtotal;

        System.out.printf("Pesanan: %d x %s = Rp %.0f\n", jumlah, menu.getNama(), subtotal);

        System.out.print("Pesan lagi? (ya/tidak): ");
        String lagi = input.next();

        if (lagi.equalsIgnoreCase("ya")) {
            pesanMenu();
        }
    }

    static void tampilkanStruk() {
        double pajak = total * 0.10;
        double layanan = 20000;
        double diskon = 0;
        double minumanGratis = 0;

        // Promo beli satu gratis satu kategori minuman jika total > 50.000
        if (total > 50000) {
            Menu minumanTermurah = cariMinumanTermurah(0, null);
            if (minumanTermurah != null) {
                minumanGratis = minumanTermurah.getHarga();
                pernahDapatMinumanGratis = true;
            }
        }

        // Diskon 10% jika total > 100.000
        if (total > 100000) {
            diskon = total * 0.10;
        }

        double grandTotal = (total - diskon + pajak + layanan - minumanGratis);

        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        System.out.printf("Subtotal\t: Rp %.0f\n", total);
        System.out.printf("Pajak (10%%)\t: Rp %.0f\n", pajak);
        System.out.printf("Layanan\t\t: Rp %.0f\n", layanan);

        if (diskon > 0) {
            System.out.printf("Diskon 10%%\t: -Rp %.0f\n", diskon);
        }

        if (pernahDapatMinumanGratis) {
            System.out.printf("Bonus Minuman\t: -Rp %.0f (Gratis 1 minuman)\n", minumanGratis);
        }

        System.out.println("-------------------------------------");
        System.out.printf("TOTAL BAYAR\t: Rp %.0f\n", grandTotal);
        System.out.println("=====================================");
    }

    // Rekursi untuk mencari minuman termurah (tanpa loop)
    static Menu cariMinumanTermurah(int index, Menu termurah) {
        if (index >= daftarMenu.length) return termurah;

        Menu sekarang = daftarMenu[index];
        if (sekarang.getKategori().equalsIgnoreCase("Minuman")) {
            if (termurah == null || sekarang.getHarga() < termurah.getHarga()) {
                termurah = sekarang;
            }
        }
        return cariMinumanTermurah(index + 1, termurah);
    }
}