import java.util.Scanner;

public class SurveiA8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] hasil = new int[jumlahResponden][jumlahPertanyaan];

        // Menyimpan hasil survei
        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden ke-" + (i + 1));

            for (int j = 0; j < jumlahPertanyaan; j++) {
                int jawaban;

                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = sc.nextInt();

                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban tidak valid, masukkan nilai 1-5.");
                    }
                } while (jawaban < 1 || jawaban > 5);

                hasil[i][j] = jawaban;
            }
        }

        // Menampilkan hasil survei yang tersimpan
        System.out.println("\n=== Hasil Survei Tersimpan ===");
        System.out.printf("%-12s", "Responden");
        for (int j = 0; j < jumlahPertanyaan; j++) {
            System.out.printf("%-5s", "P" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < jumlahResponden; i++) {
            System.out.printf("%-12d", (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.printf("%-5d", hasil[i][j]);
            }
            System.out.println();
        }

        sc.close();
    }
}