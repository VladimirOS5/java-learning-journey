public class Main {
    public static void main(String[] args) {
        // Цикл for
        System.out.println("=== Цикл for ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Итерация: " + i);
        }

        // Цикл while
        System.out.println("=== Цикл while ===");
        int j = 1;
        while (j <= 5) {
            System.out.println("While: " + j);
            j++;
        }

        // Цикл do-while (выполнится минимум 1 раз)
        System.out.println("=== Цикл do-while ===");
        int k = 1;
        do {
            System.out.println("Do-while: " + k);
            k++;
        } while (k <= 5);

        // break и continue
        System.out.println("=== Break и Continue ===");
        for (int i = 1; i <= 10; i++) {
            if (i == 3) continue;  // пропустить 3
            if (i == 7) break;     // остановить на 7
            System.out.println("i = " + i);
        }

        // Вложенные циклы: таблица умножения
        System.out.println("=== Таблица умножения ===");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.printf("%4d", row * col);
            }
            System.out.println();
        }
    }
}
