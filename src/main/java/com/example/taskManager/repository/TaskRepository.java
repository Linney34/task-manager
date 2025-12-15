package com.example.taskManager.repository;

import com.example.taskManager.entity.Task;
import com.example.taskManager.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByOwnerId(Long ownerId, Pageable pageable);


    @Query("select t from Task t where (:status is null or t.status = :status) " +
            "and (:category is null or t.category = :category) " +
            "and (:from is null or t.createdAt >= :from) " +
            "and (:to is null or t.createdAt <= :to)")
    Page<Task> filter(@Param("status") TaskStatus status,
                      @Param("category") String category,
                      @Param("from") Instant from,
                      @Param("to") Instant to,
                      Pageable pageable);
}