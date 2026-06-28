package org.example;
//12.W serwisie pracownika napisz metodę aktualizacji stanowiska,
// w której warunki dotyczące aktywności pracownika, działu i uprawnień zostaną wydzielone do osobnych metod.

public class Worker {
    private String department;
    private String position;
    private boolean hasPermission;
    private boolean isActive;

    public Worker(String department, String positionName, boolean hasPermission, boolean isActive) {
        this.department = department;
        this.position = positionName;
        this.hasPermission = hasPermission;
        this.isActive = isActive;
    }

    public boolean isActive() {
        return isActive;
    }
    public boolean allowedDepartment(String department) {
        if (this.department.equals(department)) {
            return true;
        }
        return false;
    }
    public boolean isNewPositionValid(String newPosition) {
        if (!newPosition.isEmpty()) {
            return true;

        }
        return false;
    }

    public boolean hasPositionUpdatePermission() {
        return hasPermission;
    }
    public void updatePositionName(String department, String newPosition) {
        if (isActive() && allowedDepartment(department) && isNewPositionValid(newPosition) && hasPositionUpdatePermission()) {
            this.position = newPosition;
        } else {
            System.out.println("Position " + newPosition + " has not been updated");
        }

    }




}
