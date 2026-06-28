package org.example;
//15.W serwisie logowania napisz metodę obsługującą logowanie użytkownika,
// a logikę sprawdzającą blokadę konta, poprawność hasła i aktywność konta wydziel do osobnych metod.

public class Login {
    private boolean isBlocked;
    private boolean isAccountActive;
    private String password;

    public Login(boolean isBlocked, boolean isAccountActive, String password) {
        this.isBlocked = isBlocked;
        this.isAccountActive = isAccountActive;
        this.password = password;
    }

    public boolean isNotBlocked() {
        return !isBlocked;
    }
    public boolean isAccountActive() {
        return isAccountActive;
    }
    public boolean isPasswordValid() {
        if (password == null) {
            return false;
        }
        if (password.length() < 6) {
            return false;
        }
        return password.matches("^(?=.*[A-Za-z])(?=.*\\d).{6,}$");

    }
    public boolean canUserLogin() {
        if (isNotBlocked() && isAccountActive() && isPasswordValid()) {
            return true;
        }
        return false;
    }
}
