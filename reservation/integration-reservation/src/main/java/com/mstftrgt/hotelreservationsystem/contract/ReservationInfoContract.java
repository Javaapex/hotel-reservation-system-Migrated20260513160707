package com.mstftrgt.hotelreservationsystem.contract;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record ReservationInfoContract(
        String customerFullName,
        String customerPhoneNumber,

        String customerEmailAddress,

        String reservationCode,
        String confirmationCode,
        LocalDate checkInDate,
        LocalDate checkOutDate,
        String roomTypeTitle,
        int adultGuestCount,
        int childGuestCount
) {
        Objects.requireNonNull(roomTypeTitle, "roomTypeTitle cannot be null");
        Objects.requireNonNull(checkOutDate, "checkOutDate cannot be null");
        Objects.requireNonNull(checkInDate, "checkInDate cannot be null");
        Objects.requireNonNull(confirmationCode, "confirmationCode cannot be null");
        Objects.requireNonNull(reservationCode, "reservationCode cannot be null");
        Objects.requireNonNull(customerEmailAddress, "customerEmailAddress cannot be null");
        Objects.requireNonNull(customerPhoneNumber, "customerPhoneNumber cannot be null");
        Objects.requireNonNull(customerFullName, "customerFullName cannot be null");}
