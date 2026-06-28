package org.example;

//6. W serwisie płatności napisz metodę, która sprawdza,
// czy płatność może zostać zrealizowana na podstawie kwoty i dostępności środków.

// 7. // W istniejącej metodzie serwisowej znajdź instrukcję if odpowiedzialną za walidację danych i wydziel ją do osobnej metody

public class Payment {
    private Double saldo;
    private boolean accountActive;

    public Payment(Double saldo, boolean accountActive) {
        this.saldo = saldo;
        this.accountActive = accountActive;

    }
    public boolean isAccountActive() {
        return accountActive;
    }

    public Boolean checkPayment(Double price) {
        if (price < 0) {
            return false;
        }
        if (saldo >= price && isAccountActive()) {
            return true;
        }
        return false;
    }

}
