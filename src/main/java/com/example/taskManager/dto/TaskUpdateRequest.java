package com.example.taskManager.dto;


import com.example.taskManager.enums.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class TaskUpdateRequest {

    @Size(max = 255, message = "Title must be at most 255 characters")
    private String title;

    @Size(max = 5000, message = "Title must be at most 5000 characters")
    private String description;

    @Size(max = 100, message = "Title must be at most 100 characters")
    private String category;

    private TaskStatus status;
}