import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;

class Barang {
    private String nama;
    private double harga;
    private int jumlah;

    public Barang(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
        this.jumlah = 0;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getTotal() {
        return harga * jumlah;
    }
}

class Transaksi {
    private Barang[] daftarBarang;

    public Transaksi(Barang[] daftarBarang) {
        this.daftarBarang = daftarBarang;
    }

    public double hitungSubtotal() {
        double subtotal = 0;
        for (Barang b : daftarBarang) {
            subtotal += b.getTotal();
        }
        return subtotal;
    }

    public void cetakStruk(double bayar) {
        Random rand = new Random();
        int receipt = 100000 + rand.nextInt(900000);
        int id = 100 + rand.nextInt(900);

        LocalDateTime sekarang = LocalDateTime.now();
        DateTimeFormatter tanggal = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        DateTimeFormatter jam = DateTimeFormatter.ofPattern("HH.mm");

        double subtotal = hitungSubtotal();
        double kembali = bayar - subtotal;

        System.out.println("\n\n       Fadantya Nikeisha Radisty Mart");
        System.out.println("==========================================");
        System.out.printf("%s   %s\n", tanggal.format(sekarang), jam.format(sekarang));
        System.out.printf("Receipt : %d | Order : FM%d\n", receipt, id);
        System.out.println("==========================================");
        System.out.printf("%-15s %8s %15s\n", "Nama Barang", "Qty", "Total");
        System.out.println("------------------------------------------");

        for (Barang b : daftarBarang) {
            if (b.getJumlah() > 0) {
                System.out.printf("%-15s %8d %15s\n",
                        b.getNama(), b.getJumlah(), formatRupiah(b.getTotal()));
            }
        }

        System.out.println("------------------------------------------");
        System.out.printf("%-20s %15s\n", "Total Belanja:", formatRupiah(subtotal));
        System.out.printf("%-20s %15s\n", "Uang Bayar:", formatRupiah(bayar));
        System.out.printf("%-20s %15s\n", "Kembalian:", formatRupiah(kembali));
        System.out.println("==========================================");
        System.out.println("Terima Kasih Telah Berbelanja!");
    }

    public String formatRupiah(double angka) {
        return String.format("Rp%,.0f", angka).replace(",", ".");
    }
}

public class FilkomMartOOP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Barang[] barangList = {
            new Barang("Telur", 25000),
            new Barang("Gula", 14000),
            new Barang("Beras", 60000),
            new Barang("Minyak", 20000),
            new Barang("Sabun", 5000)
        };

        for (Barang b : barangList) {
            System.out.println("Nama Barang : " + b.getNama());
            System.out.print("Jumlah Barang : ");
            b.setJumlah(input.nextInt());
            System.out.println();
        }

        Transaksi trx = new Transaksi(barangList);
        double subtotal = trx.hitungSubtotal();
        System.out.printf("Subtotal: %s\n", trx.formatRupiah(subtotal));

        System.out.print("Jumlah uang yang dibayarkan: ");
        double bayar = input.nextDouble();

        if (bayar < subtotal) {
            System.out.println("Uang tidak cukup, transaksi dibatalkan.");
        } else {
            trx.cetakStruk(bayar);
        }

        input.close();
    }
}
