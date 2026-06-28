package org.example;
//10. W serwisie magazynowym napisz metodę, która sprawdza,
// czy zamówienie może zostać zrealizowane, a następnie wydziel osobne metody dla każdego warunku sprawdzającego.
public class Warehouse {
    private int requestedQuantity;
    private int availableStock;

    public Warehouse(int requestedQuantity, int availableStock) {
        this.requestedQuantity = requestedQuantity;
        this.availableStock = availableStock;
    }

    public boolean hasEnoughStock() {
        if (requestedQuantity > availableStock ) {
            return false;
        } else {
            return true;
        }
    }
    public boolean isRequestedQuantityValid() {
    if (requestedQuantity <= 0) {
        return false;
    }
    return true;

    }
    public boolean isAvailableStockValid() {
        if (availableStock <= 0) {
            return false;
        }
        return true;
    }

    public boolean canOrderBeProcessed() {
        if (hasEnoughStock() && isRequestedQuantityValid() && isAvailableStockValid()) {
            return true;

        }
        return false;
    }

}
