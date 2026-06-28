package org.example;

import static org.example.Status.DELIVERED;
import static org.example.Status.RECEIVED;
// 3. W serwisie zamówień napisz metodę, która zwraca informację, czy zamówienie może zostać anulowane na podstawie jego statusu.
// 8. W istniejącej metodzie serwisowej znajdź instrukcję
// if odpowiedzialną za decyzję biznesową i wydziel ją do osobnej metody o nazwie opisującej intencję.


public class Order {
    private String product;
    private int quantity;
    private double price;
    private Status status;

    public Order(String product, int quantity, double price, Status status) {
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.status = status;

    }
    public String canBeCancelled() {
        if (!isCancellationAllowed()) {
            return "Order cannot be cancelled";
        } else  {
            return "Order has been cancelled";
        }

    }
    public boolean isCancellationAllowed() {
        if (status.equals(DELIVERED)) {
            return false;
        }
        if (status.equals(RECEIVED)) {
            return false;
        }
        return true;

    }
}
