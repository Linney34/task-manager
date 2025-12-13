package com.example.taskManager.dto;

import lombok.Data;


@Data
public class TaskPerUserDTO {
    private Long userId;
    private String username;
    private Long tasksTotal;
    private Long tasksDone;
}