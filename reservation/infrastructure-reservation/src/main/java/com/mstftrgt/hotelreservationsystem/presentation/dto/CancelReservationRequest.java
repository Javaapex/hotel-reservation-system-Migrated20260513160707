package com.mstftrgt.hotelreservationsystem.presentation.dto;

import com.mstftrgt.hotelreservationsystem.command.reservation.cancel.CancelReservationCommand;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record CancelReservationRequest(

        @NotBlank
        String confirmationCode

) {
        Objects.requireNonNull(confirmationCode, "confirmationCode cannot be null");
    public CancelReservationCommand toCommand(UUID reservationId) {
        Objects.requireNonNull(reservationId, "reservationId cannot be null");
        return CancelReservationCommand.builder()
                .confirmationCode(confirmationCode)
                .reservationId(reservationId)
                .build();
    }
}