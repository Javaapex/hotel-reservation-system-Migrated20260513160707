package com.mstftrgt.hotelreservationsystem.dto;

import java.util.UUID;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PaymentCreate(
        UUID reservationId,
        BigDecimal amount
) {
        Objects.requireNonNull(amount, "amount cannot be null");
        Objects.requireNonNull(reservationId, "reservationId cannot be null");
}
