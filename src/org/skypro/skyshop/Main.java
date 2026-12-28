package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Проверки невалидных данных (IllegalArgumentException) ===\n");

        // SimpleProduct — невалидные данные
        try { new SimpleProduct("", 100); }
        catch (IllegalArgumentException e) { System.out.println("SimpleProduct (пустое имя): " + e.getMessage()); }

        try { new SimpleProduct("   ", 100); }
        catch (IllegalArgumentException e) { System.out.println("SimpleProduct (пробелы): " + e.getMessage()); }

        try { new SimpleProduct(null, 100); }
        catch (IllegalArgumentException e) { System.out.println("SimpleProduct (null): " + e.getMessage()); }

        try { new SimpleProduct("Телефон", 0); }
        catch (IllegalArgumentException e) { System.out.println("SimpleProduct (цена 0): " + e.getMessage()); }

        try { new SimpleProduct("Телефон", -50); }
        catch (IllegalArgumentException e) { System.out.println("SimpleProduct (отриц. цена): " + e.getMessage()); }

        // DiscountedProduct — невалидные данные
        try { new DiscountedProduct("Ноутбук", 0, 10); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (basePrice=0): " + e.getMessage()); }

        try { new DiscountedProduct("Ноутбук", -100, 10); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (basePrice<0): " + e.getMessage()); }

        try { new DiscountedProduct("Ноутбук", 1000, -5); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (скидка < 0): " + e.getMessage()); }

        try { new DiscountedProduct("Ноутбук", 1000, 150); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (скидка > 100): " + e.getMessage()); }

        // FixPriceProduct — невалидное имя
        try { new FixPriceProduct(null); }
        catch (IllegalArgumentException e) { System.out.println("FixPriceProduct (null): " + e.getMessage()); }

        // Article — невалидное имя
        try { new Article("  ", "текст"); }
        catch (IllegalArgumentException e) { System.out.println("Article (пробелы): " + e.getMessage()); }


        System.out.println("\n=== Корзина на HashMap ===\n");

        ProductBasket basket = new ProductBasket();
        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new SimpleProduct("Молоко", 80));
        basket.addProduct(new SimpleProduct("Хлеб", 50));  // дубликат — попадёт в тот же список по ключу "Хлеб"
        basket.addProduct(new DiscountedProduct("Сыр", 200, 10));
        basket.addProduct(new FixPriceProduct("Жвачка"));

        System.out.println("Корзина после добавления:");
        basket.printBasket();


        System.out.println("\n=== Удаление продукта по имени (remove по ключу) ===\n");

        // Сценарий 1: удалить существующий продукт (все дубликаты)
        System.out.println("--- Удаляем 'Хлеб' (должно удалиться 2 шт.) ---");
        List<Product> removed = basket.removeByName("Хлеб");

        System.out.println("Удалённые продукты:");
        for (Product p : removed) {
            System.out.println("  - " + p.toString());
        }

        System.out.println("\nКорзина после удаления 'Хлеб':");
        basket.printBasket();


        // Сценарий 2: удалить несуществующий продукт
        System.out.println("\n--- Удаляем 'Шоколад' (его нет в корзине) ---");
        List<Product> removedEmpty = basket.removeByName("Шоколад");

        if (removedEmpty.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            System.out.println("Удалённые продукты:");
            for (Product p : removedEmpty) {
                System.out.println("  - " + p.toString());
            }
        }

        System.out.println("\nКорзина после попытки удалить 'Шоколад':");
        basket.printBasket();


        System.out.println("\n=== Поиск возвращает TreeMap (отсортировано по именам) ===\n");

        SearchEngine engine = new SearchEngine();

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

        // Сценарий 1: поиск "Java" — результаты в алфавитном порядке по имени
        System.out.println("--- Поиск 'Java' (TreeMap, отсортировано по имени) ---");
        TreeMap<String, Searchable> javaResults = engine.search("Java");
        System.out.println("Найдено уникальных имён: " + javaResults.size());
        // values() возвращает коллекцию значений в порядке ключей (алфавитном)
        for (Searchable item : javaResults.values()) {
            System.out.println("  - " + item.getContentType() + ": " + item.getName());
        }

        // Сценарий 2: поиск "Python"
        System.out.println("\n--- Поиск 'Python' (TreeMap, отсортировано по имени) ---");
        TreeMap<String, Searchable> pythonResults = engine.search("Python");
        System.out.println("Найдено уникальных имён: " + pythonResults.size());
        for (Searchable item : pythonResults.values()) {
            System.out.println("  - " + item.getContentType() + ": " + item.getName());
        }

        // Сценарий 3: поиск несуществующего — пустая мапа
        System.out.println("\n--- Поиск 'Kotlin' (нет результатов) ---");
        TreeMap<String, Searchable> kotlinResults = engine.search("Kotlin");
        System.out.println("Найдено уникальных имён: " + kotlinResults.size());
        if (kotlinResults.isEmpty()) {
            System.out.println("Ничего не найдено");
        }


        System.out.println("\n=== findBestMatch (поиск наиболее подходящего) ===\n");

        // Сценарий 1: объект найден
        System.out.println("--- findBestMatch('Java') ---");
        try {
            Searchable best = engine.findBestMatch("Java");
            System.out.println("Наиболее подходящий: " + best.getContentType() + " — " + best.getName());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Сценарий 2: объект не найден — исключение
        System.out.println("\n--- findBestMatch('Kotlin') ---");
        try {
            Searchable best = engine.findBestMatch("Kotlin");
            System.out.println("Наиболее подходящий: " + best.getContentType() + " — " + best.getName());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}