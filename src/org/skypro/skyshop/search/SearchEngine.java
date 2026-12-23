package org.skypro.skyshop.search;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SearchEngine {

    // Задание 1, Шаг 1: заменяем LinkedList на HashSet (без дубликатов)
    private final Set<Searchable> items = new HashSet<>();

    public void add(Searchable item) {
        items.add(item);
    }

    /**
     * Задание 2, Шаг 1: возвращает TreeSet<Searchable> вместо TreeMap.
     * Сортировка: сначала по убыванию длины имени, потом по натуральному порядку.
     */
    public TreeSet<Searchable> search(String query) {
        // Задание 2, Шаг 2: компаратор для сортировки
        Comparator<Searchable> comparator = (o1, o2) -> {
            // 1. Сравниваем по длине имени (от длинного к короткому — убывание)
            int lengthCompare = Integer.compare(o2.getName().length(), o1.getName().length());

            // 2. Если длины равны — сравниваем по натуральному порядку
            if (lengthCompare == 0) {
                return o1.getName().compareTo(o2.getName());
            }

            return lengthCompare;
        };

        TreeSet<Searchable> results = new TreeSet<>(comparator);

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            if (item.getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    /**
     * Находит объект с максимальным количеством повторений подстроки search.
     * Работает и с Set (for-each поддерживается).
     */
    public Searchable findBestMatch(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestCount = 0;

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }

            String term = item.getSearchTerm();
            if (term == null) {
                continue;
            }

            int count = countOccurrences(term, search);

            if (count > 0 && count > bestCount) {
                bestCount = count;
                best = item;
            }
        }

        if (best == null) {
            throw new BestResultNotFound(search);
        }

        return best;
    }

    /**
     * Алгоритм подсчёта вхождений подстроки через indexOf.
     */
    private int countOccurrences(String str, String substring) {
        int count = 0;
        int index = 0;
        int substringIndex = str.indexOf(substring, index);

        while (substringIndex != -1) {
            count++;
            index = substringIndex + substring.length();
            substringIndex = str.indexOf(substring, index);
        }

        return count;
    }
}