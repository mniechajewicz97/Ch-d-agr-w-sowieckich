package org.example;
//5. W serwisie rejestracji napisz metodę,
// która sprawdza poprawność adresu e-mail oraz osobną metodę, która decyduje, czy użytkownik może zostać zapisany.

public class Registration {
    private String mail;

    public Registration(String mail) {
        this.mail = mail;
    }

    public boolean emailValidation() {
        if (mail == null) {
            return false;
        }
        return mail.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public boolean canBeRegistered() {
        return emailValidation();
    }


}
