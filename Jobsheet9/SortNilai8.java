import java.util.Arrays;

public class SortNilai8 {
    public static void main(String[] args) {

        int[] nilai = {78, 65, 90, 55, 88, 72};

        System.out.println("Array sebelum sorting: " +
                Arrays.toString(nilai));

        for (int i = 0; i < nilai.length - 1; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {

                if (nilai[j] < nilai[j + 1]) {
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }

        System.out.println("Array setelah sorting descending: " +
                Arrays.toString(nilai));
    }
}