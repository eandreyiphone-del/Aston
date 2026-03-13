package ru.aston.test;

import java.util.Scanner;

public class NumberOperations {
    public static void main(String[] args) {
        // Создаем объект Scanner для чтения ввода с клавиатуры
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число:");
        int a = scanner.nextInt();

        System.out.println("Введите второе число:");
        int b = scanner.nextInt();

        // Сравнение чисел
        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        // Арифметические операции
        System.out.println("Результат сложения: " + (a + b));
        System.out.println("Результат вычитания: " + (a - b));
        System.out.println("Результат умножения: " + (a * b));

        // Проверка деления на ноль
        if (b != 0) {
            double divisionResult = (double)a / b;
            System.out.printf("Результат деления: %.2f\n", divisionResult); // вывод результата с двумя знаками после запятой
        } else {
            System.out.println("Деление на ноль невозможно.");
        }

        scanner.close(); // закрываем сканнер
    }
}
