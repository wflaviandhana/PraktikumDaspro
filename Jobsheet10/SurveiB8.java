public class SurveiB8 {
    public static void main(String[] args) {
        // Hasil survei yang telah tersimpan (10 responden x 6 pertanyaan)
        int[][] hasil = {
            {5, 4, 5, 4, 5, 4},
            {3, 3, 4, 3, 3, 4},
            {4, 5, 4, 5, 4, 5},
            {2, 3, 2, 3, 2, 3},
            {5, 5, 5, 4, 5, 5},
            {3, 4, 3, 4, 3, 4},
            {4, 4, 5, 4, 4, 5},
            {1, 2, 2, 1, 2, 2},
            {4, 3, 4, 4, 3, 4},
            {5, 4, 4, 5, 5, 4}
        };

        int jumlahResponden = hasil.length;
        int jumlahPertanyaan = hasil[0].length;

        // Menampilkan nilai rata-rata untuk setiap responden
        System.out.println("=== Rata-rata Nilai Setiap Responden ===");
        for (int i = 0; i < jumlahResponden; i++) {
            int totalResponden = 0;

            for (int j = 0; j < jumlahPertanyaan; j++) {
                totalResponden += hasil[i][j];
            }

            System.out.printf("Responden %d: %.2f%n", (i + 1),
                    (double) totalResponden / jumlahPertanyaan);
        }
    }
}