package com.mstftrgt.hotelreservationsystem;


import java.util.UUID;

public record UserContract(
        UUID id
) {
        Objects.requireNonNull(id, "id cannot be null");}