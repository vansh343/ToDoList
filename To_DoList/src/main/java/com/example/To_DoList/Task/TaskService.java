package com.example.To_DoList.Task;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.To_DoList.Task.mapperAndimpo.TaskMapper;
import com.example.To_DoList.TaskList.TaskList;
import com.example.To_DoList.TaskList.TaskListRepo;

@Service
public class TaskService {
    private final TaskRepo taskRepository;
    private final TaskListRepo taskListRepo;
 
    public TaskService(TaskRepo taskRepository, TaskListRepo taskListRepo) {
        this.taskRepository = taskRepository;
        this.taskListRepo = taskListRepo;
    }
   

    public List<Task> getTasksByTaskListId(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    public Task createTask(UUID taskListId, Task task) {
        if (null != task.getId()) {
            throw new IllegalArgumentException("task already exist");
        }

        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("task must have title");
        }
        TaaskPriority priority=Optional.ofNullable(task.getPriority()).orElse(TaaskPriority.MEDIUM);
        TaskStstus  status=TaskStstus.OPEN;

       TaskList listid=taskListRepo.findById(taskListId).orElseThrow(()-> new IllegalArgumentException("invalid taskList provided"));
       LocalDateTime created=LocalDateTime.now();
        Task saveTask= new Task(
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                status,
                priority,
                created,
                created,
                listid);
        return taskRepository.save(saveTask);

    }

public Optional<Task> getTasks(UUID taskListid, UUID id) {
    return taskRepository.findByTaskListIdAndId(taskListid, id);
}
 public Task updateTask(UUID taskListid, UUID id, Task task) {
        Optional<Task> optionalTask = taskRepository.findByTaskListIdAndId(taskListid, id);
        if (optionalTask.isEmpty()) {
            throw new IllegalArgumentException("task not found");
        }
        Task existingTask = optionalTask.get();
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(existingTask);
    }

}
