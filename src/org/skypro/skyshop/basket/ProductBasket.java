package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ProductBasket {
    // Задание 1: HashMap, где ключ — имя продукта, значение — список продуктов
    // (т.к. продукты с одинаковым именем могут быть добавлены несколько раз)
    private final Map<String, List<Product>> products = new HashMap<>();

    /**
     * Добавление продукта в корзину.
     * Используется computeIfAbsent: если списка по ключу ещё нет — создаётся новый.
     */
    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new LinkedList<>()).add(product);
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        // Перебор всех значений Map (списков продуктов)
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                totalPrice += product.getPrice();
            }
        }
        return totalPrice;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            int specialCount = 0;
            // Перебор всех значений Map через foreach
            for (List<Product> productList : products.values()) {
                // Вложенный перебор списка продуктов по имени
                for (Product product : productList) {
                    System.out.println(product.toString());
                    if (product.isSpecial()) {
                        specialCount++;
                    }
                }
            }
            System.out.println("Итого: " + getTotalPrice());
            System.out.println("Специальных товаров: " + specialCount);
        }
    }

    public boolean containsProduct(String name) {
        return products.containsKey(name);
    }

    /**
     * Задание 1: удаление всех продуктов с заданным именем.
     * Использует remove по ключу Map.
     * Возвращает список удалённых продуктов (включая дубликаты).
     * Если продукта нет — возвращает пустой список.
     */
    public List<Product> removeByName(String name) {
        // remove по ключу — возвращает список или null, если ключа нет
        List<Product> removed = products.remove(name);

        if (removed == null) {
            return new LinkedList<>(); // пустой список, если продукта не было
        }
        return removed;
    }

    public void clearBasket() {
        products.clear();
    }
}
/**/
