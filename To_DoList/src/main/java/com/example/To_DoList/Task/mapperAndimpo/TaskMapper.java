package com.example.To_DoList.Task.mapperAndimpo;

import com.example.To_DoList.Task.Task;
import com.example.To_DoList.Task.TaskDTO;

public interface TaskMapper {
    TaskDTO toDTO(Task task);

    Task toTaskEntity(TaskDTO taskDTO);

}
