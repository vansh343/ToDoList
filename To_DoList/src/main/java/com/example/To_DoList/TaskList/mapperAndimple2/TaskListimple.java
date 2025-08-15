package com.example.To_DoList.TaskList.mapperAndimple2;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.To_DoList.Task.Task;
import com.example.To_DoList.Task.TaskDTO;
import com.example.To_DoList.Task.TaskStstus;
import com.example.To_DoList.Task.mapperAndimpo.TaskMapper;
import com.example.To_DoList.TaskList.TaskList;
import com.example.To_DoList.TaskList.TaskListDTO;

@Component
public class TaskListimple implements TaskListMapper {

    private TaskMapper taskmap;

    public TaskListimple(TaskMapper taskmap) {
        this.taskmap = taskmap;
    }

    @Override
    public TaskListDTO toDTO(TaskList entity) {
       if (entity==null) return null;
       List<TaskDTO> taskDTOs=entity.getTasks()==null ? List.of() :
                          entity.getTasks().stream()
                          .map(taskmap:: toDTO)
                          .collect(Collectors.toList());

        int count=taskDTOs.size();
        

        return new TaskListDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                count,
                progress(entity.getTasks()),
                taskDTOs,
                null,
                null
                );
    }

    @Override
    public TaskList toTaskListEntity(TaskListDTO dto) {
        TaskList taskList=new TaskList();
        taskList.setId(dto.id());
        taskList.setTitle(dto.title());
        taskList.setDescription(dto.description());
        if (dto.tasks()!=null) {
            //here taskdto convert into task 
            //1. convert list of taskdto into stream(it is the flow of objects which have data)
            //2. pass each taskdto to taskmap.toTaskEntity
            //3. collect the result into a list
         //****then pass the list to taskList.setTasks****//
         //***********Optional.ofNullable(dto.tasks()).map(task->task.stream().map(taskmap::toTaskEntity)).collect(Collectors.toList());*******/////
            List<Task> tasks=dto.tasks().stream().map(taskmap::toTaskEntity).collect(Collectors.toList());
            taskList.setTasks(tasks);
        }
        return taskList;
    }
    private Double progress(List<Task> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return 0.0;
        }
        long completedCount = tasks.stream().filter(Task->TaskStstus.ClOSED==Task.getStatus()).count();
        return (double) completedCount / tasks.size() * 100;
    }

}
