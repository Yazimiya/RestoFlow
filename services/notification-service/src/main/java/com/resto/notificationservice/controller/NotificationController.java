package com.resto.notificationservice.controller;

import com.resto.notificationservice.dto.NotificationRequest;
import com.resto.notificationservice.entity.Notification;
import com.resto.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Notification> sendNotification(@RequestBody NotificationRequest request) {
        return ResponseEntity.ok(notificationService.sendNotification(request));
    }

    @PostMapping("/kitchen")
    public ResponseEntity<Notification> notifyKitchen(
            @RequestParam String orderId,
            @RequestParam String message) {
        return ResponseEntity.ok(notificationService.sendKitchenNotification(orderId, message));
    }

    @PostMapping("/bar")
    public ResponseEntity<Notification> notifyBar(
            @RequestParam String orderId,
            @RequestParam String message) {
        return ResponseEntity.ok(notificationService.sendBarNotification(orderId, message));
    }

    @GetMapping("/{recipient}")
    public ResponseEntity<List<Notification>> getNotifications(@PathVariable String recipient) {
        return ResponseEntity.ok(notificationService.getNotificationsByRecipient(recipient));
    }
}