public class SurveiC8 {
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

        // Menampilkan nilai rata-rata untuk setiap pertanyaan
        System.out.println("=== Rata-rata Nilai Setiap Pertanyaan ===");
        for (int j = 0; j < jumlahPertanyaan; j++) {
            int totalPertanyaan = 0;

            for (int i = 0; i < jumlahResponden; i++) {
                totalPertanyaan += hasil[i][j];
            }

            System.out.printf("Pertanyaan %d: %.2f%n", (j + 1),
                    (double) totalPertanyaan / jumlahResponden);
        }
    }
}