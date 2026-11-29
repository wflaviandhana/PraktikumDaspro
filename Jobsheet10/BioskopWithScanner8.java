import java.util.Scanner;

public class BioskopWithScanner8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pilihan, baris, kolom;
        String nama;
        String[][] penonton = new String[4][2];

        do {
            System.out.println("\n===== MENU BIOSKOP =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            if (pilihan == 1) {
                System.out.print("Masukkan nama: ");
                nama = sc.nextLine();

                while (true) {
                    System.out.print("Masukkan baris: ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = sc.nextInt();
                    sc.nextLine();

                    if (baris < 1 || baris > penonton.length
                            || kolom < 1 || kolom > penonton[0].length) {
                        System.out.println("Kursi tidak tersedia! Pilih baris 1-"
                                + penonton.length + " dan kolom 1-"
                                + penonton[0].length + ".");
                    } else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Kursi sudah terisi oleh "
                                + penonton[baris - 1][kolom - 1]
                                + "! Pilih kursi lain.");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data penonton berhasil disimpan.");
                        break;
                    }
                }
            } else if (pilihan == 2) {
                System.out.println("\nDaftar Penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("***");
                        } else {
                            System.out.print(penonton[i][j]);
                        }
                        System.out.print("\t");
                    }
                    System.out.println();
                }
            } else if (pilihan == 3) {
                System.out.println("Terima kasih, program selesai.");
            } else {
                System.out.println("Menu tidak tersedia!");
            }
        } while (pilihan != 3);

        sc.close();
    }
}