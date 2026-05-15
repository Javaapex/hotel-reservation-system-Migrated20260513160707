package com.mstftrgt.hotelreservationsystem.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record RoomTypeModify(
        String title,
        String description,
        BigDecimal priceForNight,
        int adultCapacity,
        int childCapacity
) {
        Objects.requireNonNull(priceForNight, "priceForNight cannot be null");
        Objects.requireNonNull(description, "description cannot be null");
        Objects.requireNonNull(title, "title cannot be null");
}
