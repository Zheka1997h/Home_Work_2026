package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    // LinkedList — условно-нефиксированный список
    private final List<Product> products = new LinkedList<>();

    public void addProduct(Product product) {
        products.add(product);
        // Код "Невозможно добавить продукт" удалён — список не ограничен
    }

    public int getTotalPrice() {
        int totalPrice = 0;
        for (Product product : products) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            int specialCount = 0;
            for (Product product : products) {
                System.out.println(product.toString());
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
            System.out.println("Итого: " + getTotalPrice());
            System.out.println("Специальных товаров: " + specialCount);
        }
    }

    public boolean containsProduct(String name) {
        for (Product product : products) {
            if (product.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Удаляет все продукты с заданным именем.
     * Возвращает список удалённых продуктов (включая дубликаты).
     * Если продукта нет — возвращает пустой список.
     * Используется Iterator для безопасного удаления во время обхода.
     */
    public List<Product> removeByName(String name) {
        List<Product> removed = new LinkedList<>();
        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equals(name)) {
                removed.add(product);
                iterator.remove(); // безопасное удаление через Iterator
            }
        }

        return removed;
    }

    public void clearBasket() {
        products.clear();
    }
}