package com.example.mini_wallet.Repository;

import com.example.mini_wallet.Entity.Notification;
import com.example.mini_wallet.Entity.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Statusa görə tapır, məsələn bütün FAILED email-lər
    List<Notification> findByStatus(NotificationStatus status);
}