import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Условия if/else
        System.out.print("Введите ваш возраст: ");
        int age = scanner.nextInt();

        if (age < 13) {
            System.out.println("Вы ребёнок");
        } else if (age < 20) {
            System.out.println("Вы подросток");
        } else if (age < 65) {
            System.out.println("Вы взрослый");
        } else {
            System.out.println("Вы пенсионер");
        }

        // Switch
        System.out.print("Введите номер дня недели (1-7): ");
        int day = scanner.nextInt();

        switch (day) {
            case 1 -> System.out.println("Понедельник");
            case 2 -> System.out.println("Вторник");
            case 3 -> System.out.println("Среда");
            case 4 -> System.out.println("Четверг");
            case 5 -> System.out.println("Пятница");
            case 6 -> System.out.println("Суббота");
            case 7 -> System.out.println("Воскресенье");
            default -> System.out.println("Неверный день");
        }

        // Тернарный оператор
        String status = (age >= 18) ? "Совершеннолетний" : "Несовершеннолетний";
        System.out.println(status);

        scanner.close();
    }
}
