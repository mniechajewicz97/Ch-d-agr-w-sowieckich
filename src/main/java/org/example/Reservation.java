package org.example;
//11. W serwisie rezerwacji napisz metodę obsługującą dodanie rezerwacji,
// a całą logikę walidacyjną opartą o if-y podziel na mniejsze metody.

import java.time.LocalDateTime;
import java.util.List;

public class Reservation {


    public boolean isCustomerDataValid(String name, String surname) {
        if (name.isEmpty() || surname.isEmpty()) {
            return false;
        }
        return true;
    }

    public boolean isReservationDateValid(LocalDateTime reservationDateTime) {
        if (reservationDateTime.isBefore(LocalDateTime.now())) {
            return false;
        }
        return true;
    }

    public boolean isGuestCountValid(int guestCount) {
        if (guestCount <= 0) {
            return false;
        }
        return true;
    }

    public boolean isSlotAvailable(LocalDateTime reservationDateTime, List<LocalDateTime> reservedSlots) {

        if (reservedSlots.contains(reservationDateTime)) {
            return false;
        }
        return true;
    }

    public void addReservation(String name, String surname, LocalDateTime reservationDateTime, int guestCount, List<LocalDateTime> reservedSlots) {

        if (isCustomerDataValid(name, surname)
                && isReservationDateValid(reservationDateTime)
                && isGuestCountValid(guestCount)
                && isSlotAvailable(reservationDateTime, reservedSlots)) {

            reservedSlots.add(reservationDateTime);
            System.out.println("Reservation has been added");
        } else {
            System.out.println("Reservation has not been added");
        }


    }


}
