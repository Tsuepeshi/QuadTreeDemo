package com.demo;

import java.util.Scanner;

public class DemoApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("ДЕМОНСТРАЦИЯ QUADTREE БИБЛИОТЕКИ");
        System.out.println("================================");

        while (true) {
            printMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    BasicDemo.run();
                    break;
                case 2:
                    BenchmarkDemo.run();
                    break;
                case 3:
                    InteractiveDemo.run();
                    break;
                case 0:
                    System.out.println("Выход...");
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nРЕЖИМЫ ДЕМОНСТРАЦИИ:");
        System.out.println("1. Базовые операции");
        System.out.println("2. Тест производительности");
        System.out.println("3. Интерактивный режим");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }
}