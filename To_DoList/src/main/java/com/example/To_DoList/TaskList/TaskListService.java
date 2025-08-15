package com.example.To_DoList.TaskList;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.To_DoList.Task.Task;

@Service
public class TaskListService {
    private final TaskListRepo taskListRepository;

    public TaskListService(TaskListRepo taskListRepository) {
        this.taskListRepository = taskListRepository;
    }

    public List<TaskList> getAllTaskLists() {
        return taskListRepository.findAll();
    }

    public TaskList createTaskList(TaskList taskListEntity) {
        if (null!= taskListEntity.getId()) {
            throw new IllegalArgumentException("Task List already exists with ID: " + taskListEntity.getId());
        } 
        if (taskListEntity.getTitle() == null || taskListEntity.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Task List title cannot be null or empty");
        }
        LocalDateTime now = LocalDateTime.now();
        taskListEntity.setCreatedDate(now);
        taskListEntity.setUpdatedDate(now);
        taskListEntity.setId(null);
        return taskListRepository.save(taskListEntity);
    }

    public Optional<TaskList> getTaskListById(UUID id) {
        return taskListRepository.findById(id);
    }

  public TaskList updateTaskList(UUID id, TaskList taskListEntity) {
        if (taskListEntity.getId() == null || !taskListEntity.getId().equals(id)) {
            throw new IllegalArgumentException("Task List ID mismatch");
        }
        TaskList existingTaskList = taskListRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Task List not found with ID: " + id));
        existingTaskList.setTitle(taskListEntity.getTitle());
        existingTaskList.setDescription(taskListEntity.getDescription());
        existingTaskList.setUpdatedDate(LocalDateTime.now());
        return taskListRepository.save(existingTaskList);
    }

    public void deleteTaskList(UUID id) {
        taskListRepository.deleteById(id);
    }

    public void deleteTaskListById(UUID id) {
        if (!taskListRepository.existsById(id)) {
            throw new IllegalArgumentException("Task List not found with ID: " + id);
        }
        taskListRepository.deleteById(id);
    }
}
