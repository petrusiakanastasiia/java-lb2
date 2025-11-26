package ua.model;

import ua.util.Utils;

public record Customer(String id, String firstName, String lastName, String email) {

    public Customer {
        Utils.validateString(id, "ID");
        Utils.validateString(firstName, "Ім'я");
        Utils.validateString(lastName, "Прізвище");
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Некоректний email");
        }
    }

    public static Customer register(String firstName, String lastName, String email) {
        return new Customer(Utils.generateId(), firstName, lastName, email);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}