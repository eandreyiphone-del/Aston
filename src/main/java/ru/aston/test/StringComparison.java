package ru.aston.test;

import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        // Создание экземпляра Scanner для ввода значений
        Scanner scanner = new Scanner(System.in);

        // Чтение первой строки
        System.out.print("Введите первую строку: ");
        String a = scanner.nextLine().trim();

        // Чтение второй строки
        System.out.print("Введите вторую строку: ");
        String b = scanner.nextLine().trim();

        // Сравниваем строки
        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        // Закрываем ресурс
        scanner.close();
    }
}
