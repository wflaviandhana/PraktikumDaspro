package Jobsheet11;

import java.util.Scanner;

// Modifikasi 3(b): jumlah layanan, jumlah hari, nama layanan, dan harga dibaca dari input
public class RekapLaundryDinamis8 {
    static void inputData(int[][] data, String[] layanan, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat " + layanan[i] + " Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga) {
        System.out.printf("%-14s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-9s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s Rp%-8d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-9d", data[i][j]);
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

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idx = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idx)) {
                idx = i;
            }
        }
        System.out.println("Layanan tertinggi: " + layanan[idx] + " (" + totalPerLayanan(data, idx) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0, max = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > max) {
                max = total;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        long totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        for (int i = 0; i < jmlLayanan; i++) {
            sc.nextLine();
            System.out.print("Nama layanan " + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
        }

        int[][] data = new int[jmlLayanan][jmlHari];
        inputData(data, layanan, sc);

        System.out.println();
        tampilData(data, layanan, harga);
        System.out.println();
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        tampilLayananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));
        System.out.println();
        tampilPendapatan(data, layanan, harga);
        sc.close();
    }
}