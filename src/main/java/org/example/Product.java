package org.example;
//4. W serwisie produktu napisz metodę, która sprawdza,
// czy produkt może zostać wystawiony na sprzedaż na podstawie ceny i liczby sztuk.

public class Product {
    private String productName;
    private Double productPrice;
    private int  productQuantity;
    public Product(String productName, Double productPrice, int productQuantity) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.productQuantity = productQuantity;

    }
    public Double totalPrice() {
       return productPrice * productQuantity;
    }

    public String  minimumPrice(Double minimumPrice) {
        if (totalPrice() < minimumPrice) {
            return "Minimum order amount is not met";
        }
        return "Your Order is processing";

    }
}
