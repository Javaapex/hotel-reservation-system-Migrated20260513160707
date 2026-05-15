package com.mstftrgt.hotelreservationsystem.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record RoomCreate(
   UUID roomTypeId,
   String roomNumber
) {
        Objects.requireNonNull(roomNumber, "roomNumber cannot be null");
        Objects.requireNonNull(roomTypeId, "roomTypeId cannot be null");}
