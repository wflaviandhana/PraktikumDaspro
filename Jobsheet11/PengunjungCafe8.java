package Jobsheet11;

public class PengunjungCafe8 {
    // for-each (Pertanyaan 2a)
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Pertanyaan 3: nomor meja + varargs (varargs harus di posisi terakhir)
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja + " - Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // Pertanyaan 4
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        daftarPengunjung();                       // tanpa argumen: tetap jalan, array kosong

        String[] tamu = {"Ali", "Budi", "Citra"}; // array dikirim langsung ke varargs
        daftarPengunjung(tamu);

        daftarPengunjung(5, "Ali", "Budi");

        System.out.println("Total 1 argumen : " + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen : " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total 5 argumen : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}