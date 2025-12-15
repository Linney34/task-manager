package com.example.taskManager.mapper;

import com.example.taskManager.dto.TaskCreateRequest;
import com.example.taskManager.dto.TaskResponse;
import com.example.taskManager.dto.TaskUpdateRequest;
import com.example.taskManager.entity.Task;
import com.example.taskManager.entity.User;
import com.example.taskManager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final ModelMapper modelMapper;
    private final TaskRepository taskRepository;

    public TaskResponse create(TaskCreateRequest request, User owner) {
        Task task = modelMapper.map(request, Task.class);
        task.setOwner(owner);
        task.setCreatedAt(Instant.now());

        Task saved = taskRepository.save(task);
        return toResponse(saved);
    }

    private TaskResponse toResponse(Task task) {
        TaskResponse dto = modelMapper.map(task, TaskResponse.class);
        dto.setOwnerId(task.getOwner().getId());
        dto.setOwnerUsername(task.getOwner().getUsername());
        return dto;
    }
}