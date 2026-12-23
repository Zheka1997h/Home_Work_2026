package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private final int price;

    public SimpleProduct(String name, int price) {
        super(name); // здесь уже сработает проверка имени
        // Задание 1: цена строго больше 0
        if (price <= 0) {
            throw new IllegalArgumentException(
                    "Цена продукта должна быть строго больше 0. Получено: " + price
            );
        }
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice();
    }
}