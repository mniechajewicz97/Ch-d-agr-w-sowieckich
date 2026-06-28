package org.example;
//18. W serwisie harmonogramu napisz metodę przypisującą pracownika do zmiany,
// a sprawdzenia dotyczące konfliktu godzin, dostępności, kwalifikacji i limitu godzin wydziel do osobnych metod.

public class Schedule {
    private Shift currentShift;
    private Shift newShift;
    private boolean isEmployeeAvailable;
    private boolean hasRequiredQualification;
    private int maxHoursLimit;
    private int workedHours;

    public Schedule(Shift currentShift, Shift newShift, boolean isEmployeeAvailable, boolean hasRequiredQualification, int maxHoursLimit, int workedHours) {
        this.currentShift = currentShift;
        this.newShift = newShift;
        this.isEmployeeAvailable = isEmployeeAvailable;
        this.hasRequiredQualification = hasRequiredQualification;
        this.maxHoursLimit = maxHoursLimit;
        this.workedHours = workedHours;

    }
    public boolean hasNoScheduleConflict() {
        if (newShift == null) {
        return false;
        }
        if (currentShift == null) {
            return true;
        }
        if (currentShift == newShift) {
            return false;
        }
        return true;
    }
    public boolean isEmployeeAvailable() {
        return isEmployeeAvailable;
    }
    public boolean hasRequiredQualification() {
        return hasRequiredQualification;
    }
    public boolean isWithinHoursLimit() {
        return workedHours + 8 <= maxHoursLimit;
    }

    public void assignEmployeeToShift() {
        if (hasNoScheduleConflict() && isEmployeeAvailable() && hasRequiredQualification() &&  isWithinHoursLimit()) {
            this.currentShift = newShift;
            this.workedHours += 8;
            System.out.println(newShift + " has been modified");
        } else {
            System.out.println(currentShift + " cannot be modified");
        }

    }




}


