package Jobsheet11;

import java.util.Scanner;

public class Kafe8 {
    static String[] namaMenu = {"Kopi Hitam", "Cappuccino", "Latte", "Teh Tarik", "Roti Bakar", "Mie Goreng"};
    static int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    // Percobaan 1 (Pertanyaan 1): fungsi tanpa parameter yang mengembalikan nilai
    public static int jumlahMenu() {
        return 6;
    }

    // Percobaan 2 + modifikasi 4a: parameter nama, member, jam kunjung
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    // Percobaan 3: fungsi dengan nilai kembalian
    public static int hitungTotalHarga8(int pilihanMenu, int banyakItem) {
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    // Percobaan 3 no.4: mengembalikan nominal diskon
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persen = 30;
        } else if (!kodePromo.isEmpty() && !kodePromo.equals("-")) {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persen += 10;
        }
        // kalikan dulu baru bagi agar tidak terpotong pada int
        return total * persen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Member? (y/n): ");
        boolean isMember = sc.nextLine().trim().equalsIgnoreCase("y");
        System.out.print("Jam kunjung (0-23): ");
        int jam = Integer.parseInt(sc.nextLine().trim());

        Menu(nama, isMember, jam);

        int totalBayar = 0;
        while (true) {
            System.out.print("\nMasukkan nomor menu (0 untuk selesai): ");
            int pilihanMenu = Integer.parseInt(sc.nextLine().trim());
            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > jumlahMenu()) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = Integer.parseInt(sc.nextLine().trim());
            int subtotal = hitungTotalHarga8(pilihanMenu, banyakItem);
            totalBayar += subtotal;
            System.out.println(namaMenu[pilihanMenu - 1] + " x" + banyakItem + " = Rp" + subtotal);
        }

        System.out.println("\nTotal harga pesanan Anda: Rp" + totalBayar);
        System.out.print("Kode promo (ketik - jika tidak ada): ");
        String kode = sc.nextLine().trim();
        int diskon = hitungDiskon(totalBayar, kode, isMember);
        System.out.println("Total harga   : Rp" + totalBayar);
        System.out.println("Diskon        : Rp" + diskon);
        System.out.println("Total dibayar : Rp" + (totalBayar - diskon));
        sc.close();
    }
}

//sc setelah modifikasi percobaan 123