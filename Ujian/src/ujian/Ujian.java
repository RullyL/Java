package ujian;

import java.util.Scanner;

public class Ujian {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        String nama_barang = "";
        int kode, qty;
        float harga = 0;
        double total;
        char member;

        System.out.println("Selamat Datang Di Kasir IndoAlfa");

        // Apa beliau punya member
        System.out.println("Apa anda punya memberas ? (y/n)");
        member = input.next().charAt(0);
        input.nextLine();

        System.out.println("Pilih barang berdasarkan codenya : ");
        System.out.println("1. Indomie - 5000");
        System.out.println("2. Roti Aoka - 6200");
        System.out.println("3. Teh Botol Green Tea - 6200");

        kode = input.nextInt();

        switch (kode) {
            case 1:
                nama_barang = "Indomie";
                harga = 5000;
                System.out.println(nama_barang + " " + harga);
                break;

            case 2:
                nama_barang = "Roti Aoka";
                harga = 6200;
                System.out.println(nama_barang + " " + harga);
                break;

            case 3:
                nama_barang = "Teh Botol Green Tea";
                harga = 7200;
                System.out.println(nama_barang + " " + harga);
                break;

            default:
                System.out.println("Kode yang anda masukan salah!");
        }

        // jumlah barang
        System.out.println("Berapa jumlah barang yang ingin anda beli : ");
        qty = input.nextInt();

        // hitung total
        total = harga * qty;

        if ((member == 'y' || member == 'Y')&& total >= 20000) {
            System.out.println("Anda Dapat Diskon 10%");
            total = harga * qty * 0.9;
        } else {
            System.out.println("Buat lah member makan anda akan mendapat diskon!!!");
        }

        // Cetak struk
        System.out.println("_----- STRUK PEMBELIAN -----_ ");
        System.out.println("Nama Barang   : " + nama_barang);
        System.out.println("Harga Satuan  : " + harga);
        System.out.println("Jumlah        : " + qty);
        System.out.println("Total Bayar   : " + total);
    }
}
