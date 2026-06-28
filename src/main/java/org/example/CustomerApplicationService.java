package org.example;
//20. W serwisie obsługi wniosku napisz rozbudowaną metodę przetwarzającą wniosek klienta,
// w której występują walidacje danych, sprawdzenie statusu klienta, historii operacji,
// limitów oraz decyzja końcowa, a następnie przebuduj ją tak, aby główna metoda była krótka
// i opierała się wyłącznie na wywołaniach jasno nazwanych metod pomocniczych.

public class CustomerApplicationService {
    private String customerName;
    private boolean isApplicationComplete;
    private boolean isCustomerActive;
    private boolean hasBlockedStatus;
    private boolean hasNegativeOperationHistory;
    private int requestedAmount;
    private int customerLimit;
    private int activeApplications;
    private int maxActiveApplications;
    private Decision decision;

    public CustomerApplicationService(String customerName, boolean isApplicationComplete, boolean isCustomerActive, boolean hasBlockedStatus, boolean hasNegativeOperationHistory, int requestedAmount, int customerLimit, int activeApplications, int maxActiveApplications) {
        this.customerName = customerName;
        this.isApplicationComplete = isApplicationComplete;
        this.isCustomerActive = isCustomerActive;
        this.hasBlockedStatus = hasBlockedStatus;
        this.hasNegativeOperationHistory = hasNegativeOperationHistory;
        this.requestedAmount = requestedAmount;
        this.customerLimit = customerLimit;
        this.activeApplications = activeApplications;
        this.maxActiveApplications = maxActiveApplications;
    }

    public boolean isApplicationDataValid() {
        if ((customerName == null || customerName.isEmpty()) || !isApplicationComplete ) {
            return false;
        }
        return true;
    }
    public boolean hasValidCustomerStatus() {
        if  (isCustomerActive && !hasBlockedStatus) {
            return true;
        }
        return false;
    }
    public boolean hasGoodOperationHistory() {
        return !hasNegativeOperationHistory;
    }
    public boolean isWithinAmountLimit() {
        if (requestedAmount <= 0) {
            return false;
        }
        return requestedAmount <= customerLimit;
    }
    public boolean isWithinApplicationLimit() {
        return activeApplications < maxActiveApplications;
    }
    public void processCustomerApplication() {
        if (isApplicationDataValid() && hasValidCustomerStatus() && hasGoodOperationHistory() && isWithinAmountLimit() && isWithinApplicationLimit()) {
            this.decision = Decision.APPROVED;
            this.activeApplications++;
            System.out.println("Decision: " + decision.name());
        } else {
            this.decision = Decision.REJECTED;
            System.out.println("Decision: " + decision.name());
        }
    }

}
