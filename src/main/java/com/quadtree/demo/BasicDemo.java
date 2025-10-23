package com.demo;

import ru.cs.vsu.com.quadtree.Point;
import ru.cs.vsu.com.quadtree.Bounds;
import ru.cs.vsu.com.quadtree.QuadTree;

import java.util.List;

public class BasicDemo {
    public static void run() {
        System.out.println("\n=== БАЗОВЫЕ ОПЕРАЦИИ QUADTREE ===");

        QuadTree tree = new QuadTree(new Bounds(0, 0, 100, 100));

        System.out.println("Создано дерево с границами: " + formatBounds(tree.getBounds()));

        // Добавляем точки
        Point[] points = {
                new Point(10, 10), new Point(20, 20), new Point(30, 30),
                new Point(80, 80), new Point(90, 90), new Point(15, 85),
                new Point(45, 45), new Point(55, 55), new Point(5, 95)
        };

        for (Point p : points) {
            tree.insert(p);
            System.out.println("  Добавлена точка: " + p);
        }

        System.out.println("\nИНФОРМАЦИЯ О ДЕРЕВЕ:");
        System.out.println("  Всего точек: " + tree.size());
        System.out.println("  Глубина дерева: " + tree.getDepth());

        // Поиск в разных областях с наглядным выводом
        Bounds[] searchAreas = {
                new Bounds(0, 0, 50, 50),    // Левый верхний квадрант
                new Bounds(50, 50, 50, 50),  // Правый нижний квадрант
                new Bounds(25, 25, 50, 50)   // Центральная область
        };

        for (Bounds area : searchAreas) {
            List<Point> results = tree.query(area);
            System.out.println("\nПОИСК В ОБЛАСТИ: " + formatBounds(area));
            System.out.println("  Найдено точек: " + results.size());
            if (!results.isEmpty()) {
                System.out.println("  Точки: " + results);
            }
        }

        // Демонстрация очистки
        System.out.println("\nОЧИСТКА ДЕРЕВА...");
        tree.clear();
        System.out.println("Точек после очистки: " + tree.size());
    }

    private static String formatBounds(Bounds bounds) {
        return String.format("от (%.1f,%.1f) до (%.1f,%.1f) [%.1f×%.1f]",
                bounds.getX(), bounds.getY(),
                bounds.getX() + bounds.getWidth(), bounds.getY() + bounds.getHeight(),
                bounds.getWidth(), bounds.getHeight());
    }
}