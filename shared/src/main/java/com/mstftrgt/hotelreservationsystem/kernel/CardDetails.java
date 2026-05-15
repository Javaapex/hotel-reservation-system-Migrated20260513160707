package com.mstftrgt.hotelreservationsystem.kernel;

import lombok.Builder;

@Builder
public record CardDetails(

        String cardNumber,
        String cardHolderName,
        String expiryDate,
        String cvv
) {
        Objects.requireNonNull(cvv, "cvv cannot be null");
        Objects.requireNonNull(expiryDate, "expiryDate cannot be null");
        Objects.requireNonNull(cardHolderName, "cardHolderName cannot be null");
        Objects.requireNonNull(cardNumber, "cardNumber cannot be null");
}
