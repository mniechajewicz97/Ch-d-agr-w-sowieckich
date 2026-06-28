package org.example;
//17. W serwisie reklamacji napisz metodę przyjmującą reklamację,
// a logikę decydującą o jej odrzuceniu lub przyjęciu rozbij na małe metody biznesowe o czytelnych nazwach.

public class Complaint {
    private boolean orderExists;
    private int daysSincePurchase;
    private String complaintReason;
    private boolean causedByCustomer;
    private boolean productEligibleForComplaint;

    public Complaint(boolean orderExists, int daysSincePurchase, String complaintReason,  boolean causedByCustomer, boolean productEligibleForComplaint) {
        this.orderExists = orderExists;
        this.daysSincePurchase = daysSincePurchase;
        this.complaintReason = complaintReason;
        this.causedByCustomer = causedByCustomer;
        this.productEligibleForComplaint = productEligibleForComplaint;
    }

    public boolean doesOrderExist() {
        return orderExists;
    }

    public boolean isComplaintWithinDeadline() {
        if (daysSincePurchase <= 365) {
            return true;
        }
        return false;

    }
    public boolean isComplaintReasonValid() {
        return complaintReason != null && !complaintReason.isEmpty();
    }
    public boolean isDamageCausedByCustomer() {
        return !causedByCustomer;
    }
    public boolean isProductEligibleForComplaint() {
        return productEligibleForComplaint;
    }

    public void acceptComplaint() {
        if (doesOrderExist() && isComplaintWithinDeadline() && isComplaintReasonValid() && isDamageCausedByCustomer() && isProductEligibleForComplaint()) {
            System.out.println("Complaint has been accepted");
        } else {
            System.out.println("Complaint has been NOT accepted");
        }
    }

}
