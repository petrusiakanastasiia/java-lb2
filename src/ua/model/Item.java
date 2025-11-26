package ua.model;

import ua.util.Utils;

public record Item(String id, String name, double price, int stock, Category category) {

    public Item {
        Utils.validateString(id, "ID");
        Utils.validateString(name, "Назва товару");
        Utils.validatePrice(price);
        Utils.validateStock(stock);
        Utils.validateNotNull(category, "Категорія");
    }

    public static Item create(String name, double price, int stock, Category category) {
        return new Item(Utils.generateId(), name, price, stock, category);
    }
}