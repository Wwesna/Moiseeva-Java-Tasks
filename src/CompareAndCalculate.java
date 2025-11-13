import java.util.Scanner;

public class CompareAndCalculate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите первое число (a): ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число (b): ");
        int b = scanner.nextInt();
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        System.out.println("\nРезультаты операций:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + a * b);
        if (a != 0 && b != 0) {
            System.out.println("a / b = " + (double)a / (double)b);
        } else {
            System.out.println("a / b = Деление на ноль невозможно");
        }

        scanner.close();
    }
}
