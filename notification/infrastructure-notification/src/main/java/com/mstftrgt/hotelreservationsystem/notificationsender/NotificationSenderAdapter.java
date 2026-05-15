package com.mstftrgt.hotelreservationsystem.notificationsender;

import com.mstftrgt.hotelreservationsystem.notification.dto.NotificationSend;
import com.mstftrgt.hotelreservationsystem.notification.port.NotificationSenderPort;
import org.springframework.stereotype.Service;

@Service
public class NotificationSenderAdapter implements NotificationSenderPort {
    @Override
    public void sendNotification(NotificationSend notificationSend) {
        Objects.requireNonNull(notificationSend, "notificationSend cannot be null");
        System.out.println
    }
}
