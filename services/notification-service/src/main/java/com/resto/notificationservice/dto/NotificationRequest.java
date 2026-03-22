package com.resto.notificationservice.dto;

import com.resto.notificationservice.enums.NotificationType;
import lombok.Data;

@Data
public class NotificationRequest {
    private String recipient;
    private String message;
    private NotificationType type;
}