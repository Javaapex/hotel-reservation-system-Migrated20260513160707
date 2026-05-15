package com.mstftrgt.hotelreservationsystem.presentation.dto;

import com.mstftrgt.hotelreservationsystem.command.reservation.checkin.CheckInReservationCommand;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record CheckInReservationRequest(

        @NotBlank
        String confirmationCode

) {
        Objects.requireNonNull(confirmationCode, "confirmationCode cannot be null");
    public CheckInReservationCommand toCommand(UUID reservationId) {
        Objects.requireNonNull(reservationId, "reservationId cannot be null");
        return CheckInReservationCommand.builder()
                .confirmationCode(confirmationCode)
                .reservationId(reservationId)
                .build();
    }
}