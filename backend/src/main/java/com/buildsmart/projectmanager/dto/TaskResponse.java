package com.buildsmart.projectmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {

    private String taskId;
    private String projectId;
    private String description;
    private String assignedDepartment;
    private String assignedTo;
    private LocalDate plannedStart;
    private LocalDate plannedEnd;
    private LocalDate actualStart;
    private LocalDate actualEnd;
    private String status;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class UpdateTaskStatusRequest {

    @NotBlank(message = "Status is required")
    private String status;
}
