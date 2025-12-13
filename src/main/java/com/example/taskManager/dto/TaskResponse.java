package com.example.taskManager.dto;

import com.example.taskManager.enums.TaskStatus;
import lombok.Data;


import java.time.Instant;


@Data
public class TaskResponse {
    private Long id;

    private String title;

    private String description;

    private TaskStatus status;

    private String category;

    private Long ownerId;

    private String ownerUsername;

    private Instant createdAt;

    private Instant updatedAt;
}