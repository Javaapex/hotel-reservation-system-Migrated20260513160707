package com.mstftrgt.hotelreservationsystem.reservation.dto;

import com.mstftrgt.hotelreservationsystem.kernel.CardDetails;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Builder
public record ReservationCreate(
        UUID userId,
        UUID roomId,
        int adultGuestCount,
        int childGuestCount,
        LocalDate checkInDate,
        LocalDate checkOutDate,
        String customerFullName,
        String customerPhoneNumber,
        String customerEmailAddress,
        String confirmationCode,
        String reservationCode,
        BigDecimal totalPrice,
        CardDetails cardDetails
) {
        Objects.requireNonNull(cardDetails, "cardDetails cannot be null");
        Objects.requireNonNull(totalPrice, "totalPrice cannot be null");
        Objects.requireNonNull(reservationCode, "reservationCode cannot be null");
        Objects.requireNonNull(confirmationCode, "confirmationCode cannot be null");
        Objects.requireNonNull(customerEmailAddress, "customerEmailAddress cannot be null");
        Objects.requireNonNull(customerPhoneNumber, "customerPhoneNumber cannot be null");
        Objects.requireNonNull(customerFullName, "customerFullName cannot be null");
        Objects.requireNonNull(checkOutDate, "checkOutDate cannot be null");
        Objects.requireNonNull(checkInDate, "checkInDate cannot be null");
        Objects.requireNonNull(roomId, "roomId cannot be null");
        Objects.requireNonNull(userId, "userId cannot be null");
}
