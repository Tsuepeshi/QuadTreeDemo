package com.demo;

import ru.cs.vsu.com.quadtree.Point;
import ru.cs.vsu.com.quadtree.Bounds;
import ru.cs.vsu.com.quadtree.QuadTree;

import java.util.ArrayList;
import java.util.List;

public class BenchmarkDemo {
    public static void run() {
        System.out.println("\n=== ТЕСТ ПРОИЗВОДИТЕЛЬНОСТИ QUADTREE ===");

        QuadTree tree = new QuadTree(new Bounds(0, 0, 1000, 1000));

        // Генерируем случайные точки
        int pointCount = 10000;
        System.out.println("Генерация " + pointCount + " случайных точек...");

        long insertStart = System.currentTimeMillis();
        for (int i = 0; i < pointCount; i++) {
            double x = Math.random() * 1000;
            double y = Math.random() * 1000;
            tree.insert(new Point(x, y));
        }
        long insertTime = System.currentTimeMillis() - insertStart;

        System.out.println("РЕЗУЛЬТАТЫ ВСТАВКИ:");
        System.out.println("  Время: " + insertTime + " мс");
        System.out.println("  Всего точек: " + tree.size());
        System.out.println("  Глубина дерева: " + tree.getDepth());

        // Сравнение с линейным поиском
        System.out.println("\nСРАВНЕНИЕ С ЛИНЕЙНЫМ ПОИСКОМ:");

        List<Point> allPoints = tree.query(new Bounds(0, 0, 1000, 1000));
        Bounds searchArea = new Bounds(200, 200, 100, 100);

        System.out.println("  Область поиска: " + formatBounds(searchArea));

        // QuadTree поиск
        long quadStart = System.nanoTime();
        List<Point> quadResults = tree.query(searchArea);
        long quadTime = System.nanoTime() - quadStart;

        // Линейный поиск
        long linearStart = System.nanoTime();
        List<Point> linearResults = new ArrayList<>();
        for (Point p : allPoints) {
            if (searchArea.contains(p)) {
                linearResults.add(p);
            }
        }
        long linearTime = System.nanoTime() - linearStart;

        System.out.println("  Найдено точек: " + quadResults.size());
        System.out.printf("  QuadTree поиск: %.3f мс\n", quadTime / 1_000_000.0);
        System.out.printf("  Линейный поиск: %.3f мс\n", linearTime / 1_000_000.0);
        System.out.printf("  Ускорение: %.1f раз\n", (double) linearTime / quadTime);
    }

    private static String formatBounds(Bounds bounds) {
        return String.format("от (%.1f,%.1f) до (%.1f,%.1f)",
                bounds.getX(), bounds.getY(),
                bounds.getX() + bounds.getWidth(), bounds.getY() + bounds.getHeight());
    }
}