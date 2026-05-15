package com.mstftrgt.hotelreservationsystem.notification.dto;

import lombok.Builder;

@Builder
public record NotificationSend(
        String content,
        String phoneNumber,
        String emailAddress
) {
        Objects.requireNonNull(emailAddress, "emailAddress cannot be null");
        Objects.requireNonNull(phoneNumber, "phoneNumber cannot be null");
        Objects.requireNonNull(content, "content cannot be null");
}
