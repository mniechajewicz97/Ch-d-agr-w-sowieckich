package org.example;
//19. W serwisie wypożyczeń napisz metodę obsługującą wypożyczenie zasobu,
// a całą logikę opartą o zagnieżdżone if-y uporządkuj przez wydzielenie metod i uproszczenie głównego przepływu.

public class RentalService {
    private boolean resourceAvailable;
    private boolean userActive;
    private boolean hasOverdueItems;
    private int borrowedItems;
    private int maxBorrowLimit;
    private String resourceName;

    public RentalService(boolean resourceAvailable, boolean userActive, boolean hasOverdueItems, int borrowedItems, int maxBorrowLimit, String resourceName) {
        this.resourceAvailable = resourceAvailable;
        this.userActive = userActive;
        this.hasOverdueItems = hasOverdueItems;
        this.borrowedItems = borrowedItems;
        this.maxBorrowLimit = maxBorrowLimit;
        this.resourceName = resourceName;
    }
    public boolean isResourceAvailable() {
        return resourceAvailable;
    }
    public boolean isUserActive() {
        return userActive;
    }
    public boolean hasNoOverdueItems() {
        return !hasOverdueItems;
    }
    public boolean isWithinBorrowLimit() {
        return borrowedItems < maxBorrowLimit;
    }

    public void borrowResource() {
        if (isResourceAvailable() && isUserActive() && hasNoOverdueItems() && isWithinBorrowLimit() ) {
            this.borrowedItems++;
            this.userActive = false;
            System.out.println(this.resourceName + " has been borrowed");

        } else {
            System.out.println(this.resourceName + " cannot be borrowed");
        }
    }
}
