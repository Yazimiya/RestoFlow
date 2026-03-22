package com.resto.notificationservice.service;

import com.resto.notificationservice.dto.NotificationRequest;
import com.resto.notificationservice.entity.Notification;
import com.resto.notificationservice.enums.NotificationStatus;
import com.resto.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification sendNotification(NotificationRequest request) {
        log.info("Sending notification to {}: {}", request.getRecipient(), request.getMessage());

        Notification notification = Notification.builder()
                .recipient(request.getRecipient())
                .message(request.getMessage())
                .type(request.getType())
                .status(NotificationStatus.SENT)
                .createdAt(LocalDateTime.now())
                .ttl(86400L) // 24 часа
                .build();

        return notificationRepository.save(notification);
    }

    public Notification sendKitchenNotification(String orderId, String message) {
        NotificationRequest request = new NotificationRequest();
        request.setRecipient("kitchen");
        request.setMessage("Заказ " + orderId + ": " + message);
        request.setType(com.resto.notificationservice.enums.NotificationType.KITCHEN_DISPLAY);
        return sendNotification(request);
    }

    public Notification sendBarNotification(String orderId, String message) {
        NotificationRequest request = new NotificationRequest();
        request.setRecipient("bar");
        request.setMessage("Заказ " + orderId + ": " + message);
        request.setType(com.resto.notificationservice.enums.NotificationType.BAR_DISPLAY);
        return sendNotification(request);
    }

    public List<Notification> getNotificationsByRecipient(String recipient) {
        return notificationRepository.findByRecipient(recipient);
    }
}