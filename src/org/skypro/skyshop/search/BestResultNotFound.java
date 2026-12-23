package org.skypro.skyshop.search;

// Задание 4: проверяемое исключение (extends Exception, не RuntimeException)
public class BestResultNotFound extends Exception {

    public BestResultNotFound(String search) {
        super("Не найдено подходящего результата для поискового запроса: '" + search + "'");
    }
}