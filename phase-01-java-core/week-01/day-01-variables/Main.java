public class Main {
    public static void main(String[] args) {
        // Переменные и типы данных
        int age = 25;
        double price = 19.99;
        char grade = 'A';
        boolean isActive = true;
        String name = "Java Developer";

        // Вывод в консоль
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
        System.out.println("Цена: " + price);
        System.out.println("Оценка: " + grade);
        System.out.println("Активен: " + isActive);

        // Арифметические операторы
        int a = 10;
        int b = 3;
        System.out.println("Сложение: " + (a + b));
        System.out.println("Вычитание: " + (a - b));
        System.out.println("Умножение: " + (a * b));
        System.out.println("Деление: " + (a / b));      // целочисленное!
        System.out.println("Остаток: " + (a % b));

        // Инкремент / декремент
        int counter = 0;
        counter++;  // counter = 1
        counter--;  // counter = 0
        System.out.println("Counter: " + counter);
    }
}
