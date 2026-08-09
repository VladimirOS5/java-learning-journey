public class Main {
    public static void main(String[] args) {
        // Вызов методов
        int sum = add(5, 3);
        System.out.println("Сумма: " + sum);

        double area = calculateCircleArea(5.0);
        System.out.println("Площадь круга: " + area);

        printGreeting("Алексей");

        // Метод с переменным числом аргументов
        int total = sumAll(1, 2, 3, 4, 5);
        System.out.println("Сумма всех: " + total);

        // Перегрузка методов
        System.out.println(multiply(2, 3));
        System.out.println(multiply(2.5, 3.5));
    }

    // Метод с возвращаемым значением
    public static int add(int a, int b) {
        return a + b;
    }

    // Метод с double
    public static double calculateCircleArea(double radius) {
        return Math.PI * radius * radius;
    }

    // Метод без возвращаемого значения (void)
    public static void printGreeting(String name) {
        System.out.println("Привет, " + name + "!");
    }

    // Varargs
    public static int sumAll(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    // Перегрузка (overloading)
    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }
}
