package com.buildsmart.projectmanager.repository;

import com.buildsmart.projectmanager.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    Optional<Notification> findByNotificationId(String notificationId);
    
    List<Notification> findByUserUserIdOrderByCreatedAtDesc(String userId);
    
    List<Notification> findByUserUserIdAndIsReadFalseOrderByCreatedAtDesc(String userId);
    
    long countByUserUserIdAndIsReadFalse(String userId);
    
    @Modifying
    @Query("UPDATE Notification n SET n.isRead = true WHERE n.user.userId = :userId AND n.isRead = false")
    int markAllAsReadForUser(String userId);
}
