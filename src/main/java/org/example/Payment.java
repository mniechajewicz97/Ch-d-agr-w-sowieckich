package org.example;

//W serwisie płatności napisz metodę, która sprawdza,
// czy płatność może zostać zrealizowana na podstawie kwoty i dostępności środków.

// 7. // W istniejącej metodzie serwisowej znajdź instrukcję if odpowiedzialną za walidację danych i wydziel ją do osobnej metody

public class Payment {
    private Double saldo;
    private boolean accountActive;

    public Payment(Double saldo, boolean accountActive) {
        this.saldo = saldo;
        this.accountActive = accountActive;

    }

    public Boolean checkPayment(Double price) {
        if (saldo >= price) {
            return true;
        }
        if (accountActive) {
            return true;
        }
        return false;
    }
    public boolean isAccountActive() {
        return accountActive;
    }
}
