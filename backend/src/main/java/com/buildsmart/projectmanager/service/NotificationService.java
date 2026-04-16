package com.buildsmart.projectmanager.service;

import com.buildsmart.projectmanager.dto.NotificationResponse;
import com.buildsmart.projectmanager.entity.*;
import com.buildsmart.projectmanager.exception.ResourceNotFoundException;
import com.buildsmart.projectmanager.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final IdGeneratorService idGeneratorService;

    @Transactional(readOnly = true)
    public List<NotificationResponse> getAllNotifications() {
        return notificationRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> getUserNotifications(String userId) {
        return notificationRepository.findByUserUserIdOrderByCreatedAtDesc(userId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public long getUnreadCount(String userId) {
        return notificationRepository.countByUserUserIdAndIsReadFalse(userId);
    }

    @Transactional
    public NotificationResponse markAsRead(String notificationId) {
        Notification notification = notificationRepository.findByNotificationId(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notification", notificationId));

        notification.setIsRead(true);
        notification = notificationRepository.save(notification);
        return mapToResponse(notification);
    }

    @Transactional
    public int markAllAsRead(String userId) {
        return notificationRepository.markAllAsReadForUser(userId);
    }

    @Transactional
    public void notifyTaskAssignment(ProjectTask task, User assignedUser) {
        Notification notification = Notification.builder()
            .notificationId(idGeneratorService.generateNotificationId())
            .user(assignedUser)
            .project(task.getProject())
            .type(NotificationType.TASK_ASSIGNED)
            .title("New Task Assigned")
            .message(String.format("You have been assigned task %s for %s project: %s",
                task.getTaskId(), task.getProject().getProjectName(), 
                task.getDescription() != null ? task.getDescription() : "No description"))
            .relatedTask(task)
            .build();

        notificationRepository.save(notification);
    }

    @Transactional
    public void notifyApprovalRequired(ApprovalRequest approval, User projectManager) {
        Notification notification = Notification.builder()
            .notificationId(idGeneratorService.generateNotificationId())
            .user(projectManager)
            .project(approval.getProject())
            .type(NotificationType.APPROVAL_REQUIRED)
            .title(approval.getApprovalType().getDisplayName() + " Approval Required")
            .message(String.format("%s approval requested for project %s: %s",
                approval.getApprovalType().getDisplayName(),
                approval.getProject().getProjectId(),
                approval.getDescription()))
            .relatedApproval(approval)
            .relatedTask(approval.getTask())
            .build();

        notificationRepository.save(notification);
    }

    @Transactional
    public void notifyApprovalStatus(ApprovalRequest approval) {
        NotificationType type = approval.getStatus() == ApprovalStatus.ACCEPTED
            ? NotificationType.APPROVAL_ACCEPTED
            : NotificationType.APPROVAL_REJECTED;

        String title = approval.getStatus() == ApprovalStatus.ACCEPTED
            ? "Approval Request Accepted"
            : "Approval Request Rejected";

        String message = approval.getStatus() == ApprovalStatus.ACCEPTED
            ? String.format("Your %s request has been approved.", approval.getApprovalType().getDisplayName())
            : String.format("Your %s request has been rejected. Reason: %s",
                approval.getApprovalType().getDisplayName(), approval.getRejectionReason());

        Notification notification = Notification.builder()
            .notificationId(idGeneratorService.generateNotificationId())
            .user(approval.getRequestedBy())
            .project(approval.getProject())
            .type(type)
            .title(title)
            .message(message)
            .relatedApproval(approval)
            .relatedTask(approval.getTask())
            .build();

        notificationRepository.save(notification);
    }

    @Transactional
    public void notifyMilestoneUpdate(ProjectMilestone milestone) {
        List<User> projectManagers = userRepository.findByRole(UserRole.PROJECT_MANAGER);
        if (projectManagers.isEmpty()) return;

        User pm = projectManagers.get(0);

        Notification notification = Notification.builder()
            .notificationId(idGeneratorService.generateNotificationId())
            .user(pm)
            .project(milestone.getProject())
            .type(NotificationType.MILESTONE_UPDATE)
            .title("Milestone " + milestone.getStatus().getDisplayName())
            .message(String.format("%s milestone has been marked as %s for %s.",
                milestone.getName(),
                milestone.getStatus().getDisplayName(),
                milestone.getProject().getProjectName()))
            .relatedMilestone(milestone)
            .build();

        notificationRepository.save(notification);
    }

    private NotificationResponse mapToResponse(Notification notification) {
        return NotificationResponse.builder()
            .notificationId(notification.getNotificationId())
            .projectId(notification.getProject().getProjectId())
            .type(notification.getType().name())
            .title(notification.getTitle())
            .message(notification.getMessage())
            .isRead(notification.getIsRead())
            .createdAt(notification.getCreatedAt())
            .relatedTaskId(notification.getRelatedTask() != null 
                ? notification.getRelatedTask().getTaskId() : null)
            .relatedApprovalId(notification.getRelatedApproval() != null 
                ? notification.getRelatedApproval().getApprovalId() : null)
            .relatedMilestoneId(notification.getRelatedMilestone() != null 
                ? notification.getRelatedMilestone().getMilestoneId() : null)
            .build();
    }
}
