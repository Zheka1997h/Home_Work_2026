package org.skypro.skyshop.search;

public class SearchEngine {
    private final Searchable[] items;

    public SearchEngine(int capacity) {
        this.items = new Searchable[capacity];
    }

    public void add(Searchable item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                return;
            }
        }
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int foundCount = 0;

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            if (item.getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results[foundCount] = item;
                foundCount++;
                if (foundCount == 5) {
                    break;
                }
            }
        }

        return results;
    }

    /**
     * Задание 3: находит объект с максимальным количеством повторений подстроки search
     * в результате getSearchTerm(). Если таких несколько — возвращает любой.
     * Если ни одного не найдено — выбрасывает BestResultNotFound.
     */
    public Searchable findBestMatch(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestCount = 0;

        for (Searchable item : items) {
            // Обработка null в массиве
            if (item == null) {
                continue;
            }

            String term = item.getSearchTerm();
            if (term == null) {
                continue;
            }

            int count = countOccurrences(term, search);

            // Берём объект, если он содержит хотя бы одно вхождение
            // и количество вхождений больше текущего максимума
            if (count > 0 && count > bestCount) {
                bestCount = count;
                best = item;
            }
        }

        // Задание 4: если ничего не нашли — выбрасываем проверяемое исключение
        if (best == null) {
            throw new BestResultNotFound(search);
        }

        return best;
    }

    /**
     * Алгоритм подсчёта количества вхождений подстроки в строку
     * через indexOf (по псевдокоду из задания).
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