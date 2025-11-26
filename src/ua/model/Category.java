package ua.model;

public enum Category {
    FOOD("Продукти харчування"),
    ELECTRONICS("Електроніка та гаджети"),
    CLOTHING("Одяг та взуття"),
    BOOKS("Книги та канцелярія");

    private final String description;

    Category(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}