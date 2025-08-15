package com.example.To_DoList.Task.mapperAndimpo;

import org.springframework.stereotype.Component;

import com.example.To_DoList.Task.Task;
import com.example.To_DoList.Task.TaskDTO;

@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public TaskDTO toDTO(Task task) {
        return new TaskDTO(
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getStatus(),
                task.getPriority(),
                task.getCreatedAt(),
                null,
        task.getTaskList() != null ? task.getTaskList().getId() : null
                 );
    }

    @Override
    public Task toTaskEntity(TaskDTO taskDTO) {
        return new Task(
                taskDTO.title(),
                taskDTO.description(),
                taskDTO.dueDate(),
                taskDTO.status(),
                taskDTO.priority(),
                null,
                null,
                null // Assuming TaskList is not needed here, or you can fetch it based on taskListId
        );

    }

}
