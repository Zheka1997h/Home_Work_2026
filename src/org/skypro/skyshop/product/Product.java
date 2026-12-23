package org.skypro.skyshop.product;

import org.skypro.skyshop.search.Searchable;

import java.util.Objects;

public abstract class Product implements Searchable {
    private final String name;

    public Product(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Название продукта не может быть пустым или состоять только из пробелов. Получено: '" + name + "'"
            );
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    @Override
    public String getSearchTerm() {
        return getName();
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    /**
     * Задание 1, Шаг 2: equals только по полю name.
     * Все стандартные проверки соблюдены: null, ссылка, класс.
     */
    @Override
    public boolean equals(Object o) {
        // Проверка на равенство ссылок
        if (this == o) return true;
        // Проверка на null и класс
        if (o == null || getClass() != o.getClass()) return false;
        // Приведение и сравнение по name
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    /**
     * hashCode только по полю name.
     */
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}