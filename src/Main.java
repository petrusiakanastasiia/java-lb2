import ua.model.Category;
import ua.model.Customer;
import ua.model.Item;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. Створення Records та Enums ===");

        // Створюємо товари різних категорій
        Item milk = Item.create("Молоко", 40.00, 100, Category.FOOD);
        Item laptop = Item.create("Ноутбук HP", 20000.00, 5, Category.ELECTRONICS);
        Item book = Item.create("Кобзар", 350.00, 20, Category.BOOKS);

        // Створюємо клієнта
        Customer client = Customer.register("Олена", "Коваленко", "olena@mail.com");

        // Records мають гарний toString() автоматично
        System.out.println(milk);
        System.out.println(client);

        System.out.println("\n=== 2. Робота зі Switch Expressions (Розрахунок знижки) ===");

        printDiscountInfo(milk);
        printDiscountInfo(laptop);
        printDiscountInfo(book);

        System.out.println("\n=== 3. Валідація в Records ===");
        try {
            // Спроба створити товар з від'ємною ціною
            Item.create("Bad Item", -100, 10, Category.FOOD);
        } catch (IllegalArgumentException e) {
            System.out.println("Успішно перехоплено помилку: " + e.getMessage());
        }
    }

    // Метод для демонстрації Switch Expression
    private static void printDiscountInfo(Item item) {

        // Новий синтаксис switch (Java 14+)
        // Він повертає значення без слова break
        double discountPercent = switch (item.category()) {
            case FOOD -> 0.05;           // 5% на їжу
            case ELECTRONICS -> 0.10;    // 10% на електроніку
            case CLOTHING -> 0.15;       // 15% на одяг
            case BOOKS -> 0.0;           // Немає знижки на книги
            // default не обов'язковий, якщо перелічені всі значення Enum
        };

        double finalPrice = item.price() * (1 - discountPercent);

        System.out.printf("Товар: %-15s | Категорія: %-15s | Знижка: %.0f%% | Фінальна ціна: %.2f грн%n",
                item.name(),
                item.category(), // або item.category().getDescription()
                discountPercent * 100,
                finalPrice);
    }
}