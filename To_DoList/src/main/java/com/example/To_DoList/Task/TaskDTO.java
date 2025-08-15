package com.example.To_DoList.Task;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDTO(
    String title,
    String description,
    LocalDateTime dueDate,
    TaskStstus status,
    TaaskPriority priority,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    UUID taskListId
) {
    public TaskDTO(Task task) {
        this(
            task.getTitle(),
            task.getDescription(),
            task.getDueDate(),
            task.getStatus(),
            task.getPriority(),
            task.getCreatedAt(),
            task.getUpdatedAt(),
            task.getTaskList().getId()
        );
    }
    
}
