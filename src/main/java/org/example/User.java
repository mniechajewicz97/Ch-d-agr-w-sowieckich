package org.example;
//1. W serwisie użytkownika napisz metodę, która sprawdza, czy podany login nie jest pusty i ma co najmniej 3 znaki.
//2. W serwisie użytkownika napisz metodę, która sprawdza, czy wiek użytkownika pozwala na założenie konta.

public class User {
    private String login;
    private String name;
    private String surname;
    private int age;

    public User(String login, String name, String surname, int age) {
        this.login = login;
        this.name = name;
        this.surname = surname;
        this.age = age;

    }

        public String loginValidator() {
        if (login.isEmpty()) {
            return "login is empty";

        } else if (login.length() < 3) {
            return "login is too short";
        }
        return "login is valid";
    }

        public String ageValidator() {
        if (age< 18) {
            return "Age is out of range";
        }
        return "Age is valid";
    }

    }
