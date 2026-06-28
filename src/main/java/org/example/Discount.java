package org.example;
//9. W serwisie rabatów napisz metodę, która oblicza, czy klient kwalifikuje się do rabatu na podstawie liczby zamówień,
// wartości koszyka i typu konta.

public class Discount {
    private AccountType accountType;
    private int completedOrdersCount;
    private double totalAmount;

    public Discount(AccountType accountType, int orderQuantity, double totalAmount) {
        this.accountType = accountType;
        this.completedOrdersCount = orderQuantity;
        this.totalAmount = totalAmount;
    }

    public boolean isEligibleForDiscount() {
        if (accountType == AccountType.VIP && completedOrdersCount > 0 && totalAmount > 0) {
            return true;
        }
        if  (accountType == AccountType.PREMIUM && completedOrdersCount > 200 && totalAmount > 150) {
            return true;
        }
        if (accountType == AccountType.NORMAL && completedOrdersCount > 1000 && totalAmount > 500) {
            return true;
        }
        return false;

    }

}
