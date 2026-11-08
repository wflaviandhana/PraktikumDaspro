import java.util.Scanner;

public class PemesananKafe8 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng",
            "Mie Goreng",
            "Roti Bakar",
            "Kentang Goreng",
            "Teh Tarik",
            "Cappucino",
            "Chocolate Ice"
        };

        int[] harga = {
            15000, 13000, 10000, 12000, 8000, 18000, 20000
        };

        System.out.println("===== MENU KAFE KAMPUS =====");

        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp" + harga[i]);
        }

        System.out.print("\nMasukkan jumlah pesanan: ");
        int jumlah = input.nextInt();
        input.nextLine();

        if (jumlah <= 0) {
            System.out.println("Jumlah pesanan harus lebih dari 0.");
            input.close();
            return;
        }

        String[] pesanan = new String[jumlah];
        int total = 0;

        for (int i = 0; i < jumlah; i++) {

            boolean ditemukan = false;

            while (!ditemukan) {

                System.out.print("\nMasukkan nama menu pesanan ke-" + (i + 1) + ": ");
                String cari = input.nextLine();

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(cari)) {
                        pesanan[i] = menu[j];
                        total += harga[j];
                        ditemukan = true;
                        System.out.println("Menu ditemukan: " + menu[j]);
                        System.out.println("Harga: Rp" + harga[j]);
                        break;
                    }
                }

                if (!ditemukan) {
                    System.out.println("Menu tidak tersedia. Silakan masukkan nama menu yang benar.");
                }
            }
        }

        System.out.println("\n===== STRUK PEMESANAN =====");

        for (int i = 0; i < pesanan.length; i++) {

            for (int j = 0; j < menu.length; j++) {

                if (pesanan[i].equals(menu[j])) {
                    System.out.println((i + 1) + ". " + pesanan[i] + " - Rp" + harga[j]);
                    break;
                }
            }
        }

        System.out.println("----------------------------");
        System.out.println("Jumlah pesanan: " + jumlah);
        System.out.println("Total pembayaran: Rp" + total);
        System.out.println("============================");

        input.close();
    }
}