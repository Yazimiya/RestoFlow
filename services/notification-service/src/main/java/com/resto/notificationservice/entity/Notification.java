package com.resto.notificationservice.entity;

import com.resto.notificationservice.enums.NotificationStatus;
import com.resto.notificationservice.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@RedisHash("notifications")
public class Notification {

    @Id
    private String id;

    private String recipient;
    private String message;
    private NotificationType type;
    private NotificationStatus status;
    private LocalDateTime createdAt;

    @TimeToLive
    private Long ttl;
}