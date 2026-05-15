package com.mstftrgt.hotelreservationsystem.notification.dto;

import com.mstftrgt.hotelreservationsystem.notification.model.NotificationType;
import lombok.Builder;

import java.util.UUID;

@Builder
public record NotificationCreate(
        UUID reservationId,
        String content,
        NotificationType type) {
        Objects.requireNonNull(type, "type cannot be null");
        Objects.requireNonNull(content, "content cannot be null");
        Objects.requireNonNull(reservationId, "reservationId cannot be null");
}
