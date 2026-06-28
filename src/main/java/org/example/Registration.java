package org.example;
//5. W serwisie rejestracji napisz metodę,
// która sprawdza poprawność adresu e-mail oraz osobną metodę, która decyduje, czy użytkownik może zostać zapisany.

public class Registration {
private String mail;

public Registration(String mail) {
    this.mail = mail;
}
public boolean emailValidation() {
    if (!mail.contains("@") || !mail.contains(".") || mail.contains(" ") || !(mail.length() < 5)) {
        return false;
    }
    return true;
}

public boolean canBeRegistered() {
    return emailValidation();
}






}
