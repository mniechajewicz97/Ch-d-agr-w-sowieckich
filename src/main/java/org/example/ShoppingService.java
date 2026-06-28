package org.example;
//16. W serwisie zakupowym napisz metodę finalizującą koszyk,
// a wszystkie warunki dotyczące dostępności produktów, limitów zakupowych,
// adresu dostawy i płatności podziel na osobne metody.

public class ShoppingService {
    private boolean productAvailable;
    private int requestedQuantity;
    private int availableStock;
    private int purchaseLimit;
    private String deliveryAddress;
    private boolean isPaymentAvailable;
    private double cartTotalAmount;
    private double userBalance;

    public ShoppingService(boolean productAvailable, int requestedQuantity, int availableStock, int purchaseLimit, String deliveryAddress, boolean isPaymentAvailable, double cartTotalAmount, double userBalance) {
        this.productAvailable = productAvailable;
        this.requestedQuantity = requestedQuantity;
        this.availableStock = availableStock;
        this.purchaseLimit = purchaseLimit;
        this.deliveryAddress = deliveryAddress;
        this.isPaymentAvailable = isPaymentAvailable;
        this.cartTotalAmount = cartTotalAmount;
        this.userBalance = userBalance;

    }

    public boolean isProductAvailable() {
        return productAvailable && availableStock >= requestedQuantity;
    }

    public boolean isWithinPurchaseLimit() {
        return requestedQuantity > 0 && requestedQuantity <= purchaseLimit;
    }

    public boolean isDeliveryAddressValid() {
        return deliveryAddress != null && !deliveryAddress.isEmpty();
    }
    public boolean canPaymentBeProcessed(){
        return isPaymentAvailable && (cartTotalAmount > 0) && userBalance >= cartTotalAmount;
    }
    public boolean canCartBeCheckedOut(){
        if (isProductAvailable() && isWithinPurchaseLimit() && isDeliveryAddressValid() && canPaymentBeProcessed()){
            return true;
        }
        return false;
    }


}
