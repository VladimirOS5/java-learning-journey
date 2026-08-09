import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Одномерный массив
        int[] numbers = {5, 2, 8, 1, 9};
        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Длина: " + numbers.length);
        System.out.println("Первый элемент: " + numbers[0]);

        // Перебор массива
        System.out.println("=== Перебор for-each ===");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Сортировка
        Arrays.sort(numbers);
        System.out.println("Отсортирован: " + Arrays.toString(numbers));

        // Поиск
        int index = Arrays.binarySearch(numbers, 8);
        System.out.println("Индекс числа 8: " + index);

        // Двумерный массив
        System.out.println("=== Двумерный массив ===");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
