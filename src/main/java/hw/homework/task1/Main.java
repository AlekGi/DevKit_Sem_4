package hw.homework.task1;

import java.util.Scanner;

/**
 * Обобщения. Создать класс Calculator и в нем 4 статичных обобщенных метода.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.println("Введите первое число: ");
        float a = scanner.nextFloat();
        System.out.println("Введите второе число: ");
        float b = scanner.nextFloat();
        System.out.println("Сумма:");
        System.out.println(calculator.sum(a, b));
        System.out.println("Деление:");
        System.out.println(calculator.divide(a, b));
        System.out.println("Умножение:");
        System.out.println(calculator.multiply(a, b));
        System.out.println("Разность:");
        System.out.println(calculator.subtract(a, b));
    }
}
