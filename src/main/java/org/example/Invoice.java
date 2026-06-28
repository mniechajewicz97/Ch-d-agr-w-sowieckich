package org.example;
//13. W serwisie faktur napisz metodę wystawiającą fakturę, a następnie wydziel z niej osobne metody sprawdzające poprawność danych klienta, pozycji faktury i możliwości wystawienia dokumentu.

public class Invoice {
    private String clientName;
    private String clientSurname;
    private String nip;
    private String itemName;
    private int quantity;
    private double price;
    private boolean isPaid;
    private boolean alreadyIssued;

    public Invoice(String clientName, String clientSurname, String nip,  String itemName, int quantity, double price, boolean isPaid, boolean alreadyIssued) {
        this.clientName = clientName;
        this.clientSurname = clientSurname;
        this.nip = nip;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
        this.isPaid = isPaid;
        this.alreadyIssued = alreadyIssued;

    }

    public boolean isClientDataValid() {
        if (!clientName.isEmpty() && !clientSurname.isEmpty() && nip.length() == 10) {

            return true;
        }
        return false;
    }

    public boolean isInvoiceItemValid() {
        if (itemName == null || itemName.isEmpty()) {
            return false;
        } else if (quantity <= 0) {
            return false;
        } else if (price <= 0) {
            return false;
        }
        return true;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public boolean isAlreadyIssued() {
        return alreadyIssued;
    }

    public boolean canInvoiceBeIssued() {
        if (isClientDataValid() && isInvoiceItemValid() && isPaid() && !isAlreadyIssued()) {
            return true;
        }
         return false;
    }
    public void issueInvoice() {
        if (canInvoiceBeIssued()) {
            System.out.println("Invoice can be issued");
        } else  {
            System.out.println("Invoice cannot be issued");
        }

    }


}


