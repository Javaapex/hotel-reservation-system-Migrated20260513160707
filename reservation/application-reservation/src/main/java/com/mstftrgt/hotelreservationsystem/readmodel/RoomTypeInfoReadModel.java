package com.mstftrgt.hotelreservationsystem.readmodel;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record RoomTypeInfoReadModel(
        String roomTypeTitle,

        String roomTypeDescription,

        BigDecimal roomTypePriceForNight,

        int roomTypeAdultCapacity,

        int roomTypeChildCapacity
) {
        Objects.requireNonNull(roomTypePriceForNight, "roomTypePriceForNight cannot be null");
        Objects.requireNonNull(roomTypeDescription, "roomTypeDescription cannot be null");
        Objects.requireNonNull(roomTypeTitle, "roomTypeTitle cannot be null");}
