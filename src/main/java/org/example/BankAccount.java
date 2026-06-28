package org.example;
//14. W serwisie konta bankowego napisz metodę realizującą przelew,
// a warunki dotyczące salda, limitu dziennego, aktywności konta i poprawności odbiorcy rozbij na osobne metody.

public class BankAccount {
    private double balance;
    private double dailyLimit;
    private double usedDailyLimit;
    private boolean accountActive;

    public BankAccount(double balance, double dailyLimit, double usedDailyLimit, boolean accountActive) {
        this.balance = balance;
        this.dailyLimit = dailyLimit;
        this.usedDailyLimit = usedDailyLimit;
        this.accountActive = accountActive;
    }

    public boolean hasEnoughBalance(double transferAmount) {
        return balance >= transferAmount;
    }

    public boolean isWithinDailyLimit(double transferAmount) {
        return transferAmount <= (dailyLimit - usedDailyLimit);
    }

    public boolean isAccountActive() {
        return accountActive;
    }

    public boolean isRecipientValid(String recipientNameAndSurname, String recipientIBAN) {
        if (recipientNameAndSurname == null || recipientIBAN == null) {
            return false;
        }
        if (recipientNameAndSurname.isEmpty()) {
            return false;
        }
        if (recipientIBAN.length() != 28) {
            return false;
        }
        return true;
    }

    public boolean isTransferAmountValid(double transferAmount) {
        return transferAmount > 0;
    }

    public void makeTransfer(String recipientNameAndSurname, String recipientIBAN,  double transferAmount) {
        if (hasEnoughBalance(transferAmount) && isWithinDailyLimit(transferAmount) && isAccountActive() && isTransferAmountValid(transferAmount) && isRecipientValid(recipientNameAndSurname, recipientIBAN)) {
            this.balance = this.balance - transferAmount;
            this.usedDailyLimit = this.usedDailyLimit + transferAmount;
        } else {
            System.out.println("Transfer cannot be made");
        }
    }

}
