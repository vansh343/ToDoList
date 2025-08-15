package com.example.To_DoList.Task;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.To_DoList.Task.mapperAndimpo.TaskMapper;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "http://localhost:8080")
@RestController
@RequestMapping("/task")
public class TaskController {
     private TaskService taskService;
     private TaskMapper taskMapper;


    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }


    @GetMapping("/ListOfTask{id}")
    public List<TaskDTO> getAllTaskDTO(@PathVariable("id") UUID id) {
        return taskService.getTasksByTaskListId(id).stream().map(taskMapper::toDTO).toList();
    }
     @PostMapping("/ListOfTask{id}")
     public TaskDTO createTaskDTO(@PathVariable("id") UUID taskListId,@RequestBody TaskDTO taskDTO) {
         Task task= taskService.createTask(taskListId,taskMapper.toTaskEntity(taskDTO));
         return taskMapper.toDTO(task);
     }
     
    @GetMapping("/ListOfTask/{taskId}")
    public TaskDTO getTaskDTO(@PathVariable("id") UUID id,@PathVariable("taskId") UUID taskId) {
        return taskService.getTasks(id, taskId).map(taskMapper::toDTO).orElse(null);
    }
}
