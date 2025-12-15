package com.example.taskManager.mapper;

import com.example.taskManager.dto.TaskCreateRequest;
import com.example.taskManager.dto.TaskResponse;
import com.example.taskManager.dto.TaskUpdateRequest;
import com.example.taskManager.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;


@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mappings({
            @Mapping(target = "owner", ignore = true),
            @Mapping(target = "createdAt", ignore = true),
            @Mapping(target = "updatedAt", ignore = true)
    })
    Task toEntity(TaskCreateRequest dto);

    @Mappings({
        @Mapping(source = "owner.id", target = "ownerId"),
        @Mapping(source = "owner.username", target = "ownerUsername")
    })
    TaskResponse toDto(Task task);

    void updateFromDto(
            TaskUpdateRequest dto,
            @MappingTarget Task entity
    );
}