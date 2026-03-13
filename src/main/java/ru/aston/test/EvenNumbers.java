package ru.aston.test;

public class EvenNumbers {
    public static void main(String[] args) {
        // Исходный массив
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // Цикл перебора элементов массива
        for (int number : numbers) {
            // Проверка на четность
            if (number % 2 == 0) {
                System.out.println(number);
            }
        }
    }
}
