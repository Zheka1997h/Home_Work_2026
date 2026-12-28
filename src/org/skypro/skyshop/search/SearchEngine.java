package org.skypro.skyshop.search;

import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;
import java.util.Map;

public class SearchEngine {
    // LinkedList — условно-нефиксированный список
    private final List<Searchable> items = new LinkedList<>();

    public void add(Searchable item) {
        items.add(item);
    }

    /**
     * Задание 2: поиск возвращает TreeMap<String, Searchable>,
     * где ключ — уникальное имя объекта, значение — сам объект.
     * TreeMap автоматически сортирует по ключу (имени) в алфавитном порядке.
     */
    public TreeMap<String, Searchable> search(String query) {
        TreeMap<String, Searchable> results = new TreeMap<>();

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            if (item.getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                // Ключ — имя объекта. Если несколько объектов с одинаковым именем,
                // последний перезапишет предыдущий (критерий: уникальный ключ)
                results.put(item.getName(), item);
            }
        }

        return results;
    }

    /**
     * Находит объект с максимальным количеством повторений подстроки search.
     * Если ни одного вхождения не найдено — выбрасывает BestResultNotFound.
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
     * Алгоритм подсчёта вхождений подстроки через indexOf (по псевдокоду из задания).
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