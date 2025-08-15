package com.example.To_DoList.TaskList;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.To_DoList.Task.Task;
import com.example.To_DoList.TaskList.mapperAndimple2.TaskListMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/taskList")
public class TaskListController {
    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping("/all")
    public List<TaskListDTO> getAllTaskLists() {
        return taskListService.getAllTaskLists()
                .stream()
                .map(taskListMapper::toDTO)
                .collect(Collectors.toList());

    }

    @PostMapping("/create/taskList")
    public TaskListDTO postMethodName(@RequestBody TaskListDTO taskListDTO) {
        if (taskListDTO == null) {
            throw new IllegalArgumentException("Task List DTO cannot be null");
        }
        TaskList taskListEntity = taskListService.createTaskList(taskListMapper.toTaskListEntity(taskListDTO));
        return taskListMapper.toDTO(taskListEntity);
    }

    @GetMapping("/{id}")
    public Optional<TaskListDTO> getTaskListById(@PathVariable("id") UUID id) {
        return taskListService.getTaskListById(id)
                .map(taskListMapper::toDTO);
    }

    @PutMapping("/{id}")
    public TaskListDTO putMethodName(@PathVariable("id") UUID id, @RequestBody TaskListDTO taskListDTO) {
        TaskList UpgradeTaskList1 = taskListService.updateTaskList(id, taskListMapper.toTaskListEntity(taskListDTO));
        return taskListMapper.toDTO(UpgradeTaskList1);

    }

    @DeleteMapping("/{id}")
    public void deleteTaskListById(@PathVariable("id") UUID id) {
        taskListService.deleteTaskListById(id);
    }
}