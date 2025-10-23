package com.demo;

import ru.cs.vsu.com.quadtree.Point;
import ru.cs.vsu.com.quadtree.Bounds;
import ru.cs.vsu.com.quadtree.QuadTree;

import java.util.List;
import java.util.Scanner;

public class InteractiveDemo {
    private static QuadTree tree;
    private static final Bounds WORLD_BOUNDS = new Bounds(0, 0, 100, 100);

    public static void run() {
        tree = new QuadTree(WORLD_BOUNDS);
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== ИНТЕРАКТИВНЫЙ РЕЖИМ QUADTREE ===");

        while (true) {
            printInteractiveMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addPointInteractive(scanner);
                case 2 -> addRandomPointsInteractive(scanner);
                case 3 -> searchAreaInteractive(scanner);
                case 4 -> clearTree();
                case 5 -> showTreeDepthAndStructure();
                case 6 -> findNearestPointsDemo(scanner);
                case 0 -> { return; }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    private static void printInteractiveMenu() {
        System.out.println("\n--- Текущее состояние ---");
        System.out.println("Точек: " + tree.size() + " | Глубина: " + tree.getDepth());
        System.out.println("\nДействия:");
        System.out.println("1. Добавить точку вручную");
        System.out.println("2. Добавить случайные точки");
        System.out.println("3. Поиск в области");
        System.out.println("4. Очистить дерево");
        System.out.println("5. Показать глубину и структуру");
        System.out.println("6. Найти ближайшие точки");
        System.out.println("0. Назад в меню");
        System.out.print("Ваш выбор: ");
    }

    private static void addPointInteractive(Scanner scanner) {
        System.out.print("Введите X координату (0-100): ");
        double x = scanner.nextDouble();
        System.out.print("Введите Y координату (0-100): ");
        double y = scanner.nextDouble();

        if (x < 0 || x > 100 || y < 0 || y > 100) {
            System.out.println("Координаты должны быть в диапазоне 0-100!");
            return;
        }

        Point point = new Point(x, y);
        if (tree.insert(point)) {
            System.out.println("Точка " + point + " успешно добавлена!");
        } else {
            System.out.println("Не удалось добавить точку " + point);
        }
    }

    private static void addRandomPointsInteractive(Scanner scanner) {
        System.out.print("Сколько случайных точек добавить?: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Количество должно быть положительным!");
            return;
        }

        System.out.println("Добавляем " + count + " случайных точек...");
        int added = 0;

        for (int i = 0; i < count; i++) {
            double x = Math.random() * 100;
            double y = Math.random() * 100;
            if (tree.insert(new Point(x, y))) {
                added++;
            }
        }

        System.out.println("Успешно добавлено " + added + " точек!");
    }

    private static void searchAreaInteractive(Scanner scanner) {
        System.out.println("Введите область поиска:");
        System.out.print("X: ");
        double x = scanner.nextDouble();
        System.out.print("Y: ");
        double y = scanner.nextDouble();
        System.out.print("Ширина: ");
        double width = scanner.nextDouble();
        System.out.print("Высота: ");
        double height = scanner.nextDouble();

        Bounds searchArea = new Bounds(x, y, width, height);

        if (!WORLD_BOUNDS.intersects(searchArea)) {
            System.out.println("Область поиска вне границ мира!");
            return;
        }

        long startTime = System.nanoTime();
        List<Point> results = tree.query(searchArea);
        long searchTime = System.nanoTime() - startTime;

        System.out.println("\nРЕЗУЛЬТАТЫ ПОИСКА:");
        System.out.println("Область: " + formatBounds(searchArea));
        System.out.println("Найдено точек: " + results.size());
        System.out.printf("Время поиска: %.3f мс\n", searchTime / 1_000_000.0);

        if (!results.isEmpty()) {
            System.out.println("Первые 5 точек:");
            for (int i = 0; i < Math.min(results.size(), 5); i++) {
                System.out.println("  " + results.get(i));
            }
        }
    }

    private static void clearTree() {
        tree.clear();
        System.out.println("Дерево очищено!");
    }

    private static void showTreeDepthAndStructure() {
        System.out.println("\n=== ГЛУБИНА И СТРУКТУРА ДЕРЕВА ===");

        int depth = tree.getDepth();
        int pointCount = tree.size();

        System.out.println("Текущая глубина дерева: " + depth);
        System.out.println("Всего точек: " + pointCount);

        // Анализируем как глубина связана с количеством точек
        System.out.println("\nАНАЛИЗ СТРУКТУРЫ:");

        if (depth == 0) {
            System.out.println("Дерево пустое или содержит мало точек");
            System.out.println("Все точки в корневом узле");
        } else if (depth == 1) {
            System.out.println("Дерево разделено на 4 основных квадранта");
            System.out.println("Точек достаточно для первого уровня разделения");
        } else if (depth == 2) {
            System.out.println("Глубина 2: некоторые квадранты разделены дальше");
            System.out.println("Плотное распределение точек требует deeper структуры");
        } else if (depth >= 3) {
            System.out.println("Глубокая структура: " + depth + " уровней");
            System.out.println("Много точек сгруппировано в плотные кластеры");
        }

        // Показываем распределение по основным квадрантам
        if (pointCount > 0) {
            System.out.println("\nРАСПРЕДЕЛЕНИЕ ПО ОСНОВНЫМ КВАДРАНТАМ:");

            String[] quadrantNames = {"СЗ", "СВ", "ЮЗ", "ЮВ"};
            Bounds[] quadrants = {
                    new Bounds(0, 0, 50, 50), new Bounds(50, 0, 50, 50),
                    new Bounds(0, 50, 50, 50), new Bounds(50, 50, 50, 50)
            };

            for (int i = 0; i < quadrants.length; i++) {
                int count = tree.query(quadrants[i]).size();
                double percent = (double) count / pointCount * 100;
                System.out.printf("  %s: %d точек (%.1f%%)\n",
                        quadrantNames[i], count, percent);
            }


        }
    }

    private static void findNearestPointsDemo(Scanner scanner) {
        System.out.println("\n=== ПОИСК БЛИЖАЙШИХ ТОЧЕК ===");

        if (tree.isEmpty()) {
            System.out.println("Дерево пустое! Добавьте точки сначала.");
            return;
        }

        System.out.print("Введите точку для поиска соседей:\n");
        System.out.print("X: ");
        double x = scanner.nextDouble();
        System.out.print("Y: ");
        double y = scanner.nextDouble();

        Point target = new Point(x, y);

        // Ищем точки в радиусе вокруг целевой точки
        double[] radii = {10, 20, 30};

        for (double radius : radii) {
            Bounds searchCircle = new Bounds(
                    x - radius, y - radius,
                    radius * 2, radius * 2
            );

            long startTime = System.nanoTime();
            List<Point> neighbors = tree.query(searchCircle);
            long searchTime = System.nanoTime() - startTime;

            System.out.printf("\nПоиск в радиусе %.1f вокруг %s:\n", radius, target);
            System.out.printf("Найдено точек: %d\n", neighbors.size());
            System.out.printf("Время поиска: %.3f мс\n", searchTime / 1_000_000.0);

            if (!neighbors.isEmpty()) {
                System.out.println("Ближайшие точки:");
                for (int i = 0; i < Math.min(neighbors.size(), 3); i++) {
                    Point p = neighbors.get(i);
                    double distance = calculateDistance(target, p);
                    System.out.printf("  %s (расстояние: %.2f)\n", p, distance);
                }
            }
        }

        System.out.println("\nВывод: QuadTree эффективно находит точки в заданной области");
        System.out.println("без перебора всех точек благодаря пространственной индексации");
    }

    private static double calculateDistance(Point p1, Point p2) {
        double dx = p1.getX() - p2.getX();
        double dy = p1.getY() - p2.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    private static String formatBounds(Bounds bounds) {
        return String.format("от (%.1f,%.1f) до (%.1f,%.1f)",
                bounds.getX(), bounds.getY(),
                bounds.getX() + bounds.getWidth(), bounds.getY() + bounds.getHeight());
    }
}