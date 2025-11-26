package ua.util;

import java.util.UUID;

public class Utils {

    public static void validateString(String value, String fieldName) {
        if (!ValidationHelper.isStringValid(value)) {
            throw new IllegalArgumentException("Помилка: Поле '" + fieldName + "' не коректне.");
        }
    }

    public static void validatePrice(double price) {
        if (!ValidationHelper.isPriceValid(price)) {
            throw new IllegalArgumentException("Помилка: Ціна не може бути від'ємною.");
        }
    }

    public static void validateStock(int stock) {
        if (!ValidationHelper.isStockValid(stock)) {
            throw new IllegalArgumentException("Помилка: Кількість не може бути від'ємною.");
        }
    }

    public static void validateNotNull(Object o, String fieldName) {
        if (o == null) {
            throw new IllegalArgumentException("Помилка: " + fieldName + " не може бути null.");
        }
    }

    public static String generateId() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}