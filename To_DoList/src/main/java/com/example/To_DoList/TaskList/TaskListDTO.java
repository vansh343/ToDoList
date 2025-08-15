package com.example.To_DoList.TaskList;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.example.To_DoList.Task.TaskDTO;

public record TaskListDTO(
    UUID id,
    String title,
    String description,
    Integer count,
    Double progress,
    List <TaskDTO> tasks,
    LocalDateTime createdDate,
    LocalDateTime updatedDate
) {
 
} 
