package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Задание 2: демонстрация проверок (невалидные данные) ===\n");

        // 1. SimpleProduct — пустое название
        try {
            new SimpleProduct("", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("SimpleProduct с пустым названием: " + e.getMessage());
        }

        // 2. SimpleProduct — название из пробелов
        try {
            new SimpleProduct("   ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("SimpleProduct с названием из пробелов: " + e.getMessage());
        }

        // 3. SimpleProduct — null-название
        try {
            new SimpleProduct(null, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("SimpleProduct с null-названием: " + e.getMessage());
        }

        // 4. SimpleProduct — неположительная цена
        try {
            new SimpleProduct("Телефон", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("SimpleProduct с ценой 0: " + e.getMessage());
        }

        try {
            new SimpleProduct("Телефон", -50);
        } catch (IllegalArgumentException e) {
            System.out.println("SimpleProduct с отрицательной ценой: " + e.getMessage());
        }

        // 5. DiscountedProduct — неположительная базовая цена
        try {
            new DiscountedProduct("Ноутбук", 0, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("DiscountedProduct с basePrice=0: " + e.getMessage());
        }

        try {
            new DiscountedProduct("Ноутбук", -100, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("DiscountedProduct с basePrice<0: " + e.getMessage());
        }

        // 6. DiscountedProduct — неверный процент скидки
        try {
            new DiscountedProduct("Ноутбук", 1000, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("DiscountedProduct со скидкой < 0: " + e.getMessage());
        }

        try {
            new DiscountedProduct("Ноутбук", 1000, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("DiscountedProduct со скидкой > 100: " + e.getMessage());
        }

        // 7. FixPriceProduct — невалидное название
        try {
            new FixPriceProduct(null);
        } catch (IllegalArgumentException e) {
            System.out.println("FixPriceProduct с null-названием: " + e.getMessage());
        }

        // 8. Article — пустое название
        try {
            new Article("  ", "текст");
        } catch (IllegalArgumentException e) {
            System.out.println("Article с названием из пробелов: " + e.getMessage());
        }

        System.out.println("\n=== Задание 5: демонстрация поиска BestMatch ===\n");

        // Создаём поисковый движок
        SearchEngine engine = new SearchEngine(10);

        // Добавляем статьи и товары
        engine.add(new Article(
                "Java для начинающих",
                "Java — это язык программирования. Изучите Java с нуля."
        ));
        engine.add(new Article(
                "Python для начинающих",
                "Python — популярный язык. Python прост в изучении."
        ));
        engine.add(new Article(
                "Продвинутая Java",
                "Многопоточность в Java и паттерны Java-разработки."
        ));
        engine.add(new SimpleProduct("Java книга", 500));
        engine.add(new SimpleProduct("Python книга", 400));
        engine.add(new DiscountedProduct("Java курс", 1000, 20));

        // Сценарий 1: нужный объект существует
        System.out.println("--- Сценарий 1: объект найден ---");
        try {
            Searchable best = engine.findBestMatch("Java");
            System.out.println("Наиболее подходящий для 'Java': " + best.getSearchTerm());
            // Ожидаемо: статья "Продвинутая Java" — там 3 вхождения "Java"
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Сценарий 2: объект не найден — выбрасывается исключение
        System.out.println("\n--- Сценарий 2: объект не найден ---");
        try {
            Searchable best = engine.findBestMatch("Kotlin");
            System.out.println("Наиболее подходящий для 'Kotlin': " + best.getSearchTerm());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Дополнительный сценарий: поиск "Python"
        System.out.println("\n--- Дополнительный сценарий: 'Python' ---");
        try {
            Searchable best = engine.findBestMatch("Python");
            System.out.println("Наиболее подходящий для 'Python': " + best.getSearchTerm());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}