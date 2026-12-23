package org.skypro.skyshop.search;

// Проверяемое исключение (extends Exception, не RuntimeException)
public class BestResultNotFound extends Exception {

    public BestResultNotFound(String search) {
        super("Не найдено подходящего результата для поискового запроса: '" + search + "'");
    }
}

/**/
