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
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Проверки невалидных данных (IllegalArgumentException) ===\n");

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

        try { new DiscountedProduct("Ноутбук", 0, 10); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (basePrice=0): " + e.getMessage()); }

        try { new DiscountedProduct("Ноутбук", -100, 10); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (basePrice<0): " + e.getMessage()); }

        try { new DiscountedProduct("Ноутбук", 1000, -5); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (скидка < 0): " + e.getMessage()); }

        try { new DiscountedProduct("Ноутбук", 1000, 150); }
        catch (IllegalArgumentException e) { System.out.println("DiscountedProduct (скидка > 100): " + e.getMessage()); }

        try { new FixPriceProduct(null); }
        catch (IllegalArgumentException e) { System.out.println("FixPriceProduct (null): " + e.getMessage()); }

        try { new Article("  ", "текст"); }
        catch (IllegalArgumentException e) { System.out.println("Article (пробелы): " + e.getMessage()); }


        System.out.println("\n=== Корзина на HashMap ===\n");

        ProductBasket basket = new ProductBasket();
        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new SimpleProduct("Молоко", 80));
        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new DiscountedProduct("Сыр", 200, 10));
        basket.addProduct(new FixPriceProduct("Жвачка"));

        System.out.println("Корзина после добавления:");
        basket.printBasket();


        System.out.println("\n=== Удаление продукта по имени ===\n");

        System.out.println("--- Удаляем 'Хлеб' (должно удалиться 2 шт.) ---");
        List<Product> removed = basket.removeByName("Хлеб");

        System.out.println("Удалённые продукты:");
        for (Product p : removed) {
            System.out.println("  - " + p.toString());
        }

        System.out.println("\nКорзина после удаления 'Хлеб':");
        basket.printBasket();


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


        System.out.println("\n=== Задание 1: HashSet — дубликаты не добавляются ===\n");

        SearchEngine engine = new SearchEngine();

        // Добавляем объекты с разными именами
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

        // Попытка добавить дубликат — не добавится (equals/hashCode по name)
        System.out.println("Добавляем дубликат 'Java книга'...");
        engine.add(new SimpleProduct("Java книга", 999)); // тот же name — не добавится
        System.out.println("Дубликат не добавлен (проверка через HashSet + equals/hashCode).\n");


        System.out.println("=== Задание 2: TreeSet с компаратором ===\n");
        System.out.println("Сортировка: от длинного имени к короткому, при равной длине — по алфавиту.\n");

        // Сценарий 1: поиск "Java" — результаты отсортированы по компаратору
        System.out.println("--- Поиск 'Java' (TreeSet, компаратор) ---");
        TreeSet<Searchable> javaResults = engine.search("Java");
        System.out.println("Найдено результатов: " + javaResults.size());
        for (Searchable item : javaResults) {
            System.out.println("  - [" + item.getName().length() + " симв.] "
                    + item.getContentType() + ": " + item.getName());
        }

        // Сценарий 2: поиск "Python"
        System.out.println("\n--- Поиск 'Python' (TreeSet, компаратор) ---");
        TreeSet<Searchable> pythonResults = engine.search("Python");
        System.out.println("Найдено результатов: " + pythonResults.size());
        for (Searchable item : pythonResults) {
            System.out.println("  - [" + item.getName().length() + " симв.] "
                    + item.getContentType() + ": " + item.getName());
        }

        // Сценарий 3: поиск несуществующего — пустой TreeSet
        System.out.println("\n--- Поиск 'Kotlin' (нет результатов) ---");
        TreeSet<Searchable> kotlinResults = engine.search("Kotlin");
        System.out.println("Найдено результатов: " + kotlinResults.size());
        if (kotlinResults.isEmpty()) {
            System.out.println("Ничего не найдено");
        }


        System.out.println("\n=== findBestMatch (поиск наиболее подходящего) ===\n");

        System.out.println("--- findBestMatch('Java') ---");
        try {
            Searchable best = engine.findBestMatch("Java");
            System.out.println("Наиболее подходящий: " + best.getContentType() + " — " + best.getName());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n--- findBestMatch('Kotlin') ---");
        try {
            Searchable best = engine.findBestMatch("Kotlin");
            System.out.println("Наиболее подходящий: " + best.getContentType() + " — " + best.getName());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}