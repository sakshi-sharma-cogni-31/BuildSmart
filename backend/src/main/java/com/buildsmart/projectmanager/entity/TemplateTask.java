package com.buildsmart.projectmanager.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "template_tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TemplateTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String taskTemplateId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DepartmentCode assignedDepartment;

    @Column(nullable = false)
    private Integer estimatedDurationDays;

    @Column(nullable = false, length = 10)
    private String milestoneId;

    @Column(length = 500)
    private String dependencies;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id", nullable = false)
    private ProjectTemplate template;
}
