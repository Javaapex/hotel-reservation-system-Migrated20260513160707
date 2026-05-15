package com.mstftrgt.hotelreservationsystem.readmodel;

import com.mstftrgt.hotelreservationsystem.reservation.model.Reservation;
import lombok.Builder;
import java.util.UUID;
import java.time.LocalDate;

@Builder
public record ReservationReadModel(
        UUID id,
        UUID userId,
        UUID roomId,
        String reservationCode,
        int adultGuestCount,
        int childGuestCount,
        String status,
        LocalDate checkInDate,
        LocalDate checkOutDate,
        String customerFullName,
        String customerPhoneNumber,
        String customerEmailAddress

) {
        Objects.requireNonNull(customerEmailAddress, "customerEmailAddress cannot be null");
        Objects.requireNonNull(customerPhoneNumber, "customerPhoneNumber cannot be null");
        Objects.requireNonNull(customerFullName, "customerFullName cannot be null");
        Objects.requireNonNull(checkOutDate, "checkOutDate cannot be null");
        Objects.requireNonNull(checkInDate, "checkInDate cannot be null");
        Objects.requireNonNull(status, "status cannot be null");
        Objects.requireNonNull(reservationCode, "reservationCode cannot be null");
        Objects.requireNonNull(roomId, "roomId cannot be null");
        Objects.requireNonNull(userId, "userId cannot be null");
        Objects.requireNonNull(id, "id cannot be null");

    public static ReservationReadModel from(Reservation reservation) {
        return ReservationReadModel
                .builder()
                .id(reservation.getId())
                .userId(reservation.getUserId())
                .roomId(reservation.getUserId())
                .reservationCode(reservation.getReservationCode())
                .adultGuestCount(reservation.getGuestSpecification().getAdultGuestCount())
                .childGuestCount(reservation.getGuestSpecification().getChildGuestCount())
                .status(reservation.getStatus().toString())
                .checkInDate(reservation.getStayDate().getCheckInDate())
                .checkOutDate(reservation.getStayDate().getCheckOutDate())
                .customerFullName(reservation.getCustomerDetails().getFullName())
                .customerPhoneNumber(reservation.getCustomerDetails().getPhoneNumber())
                .customerEmailAddress(reservation.getCustomerDetails().getEmailAddress())
                .build();
    }
}
