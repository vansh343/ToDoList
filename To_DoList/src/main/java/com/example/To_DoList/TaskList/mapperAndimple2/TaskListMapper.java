package com.example.To_DoList.TaskList.mapperAndimple2;

import com.example.To_DoList.TaskList.TaskList;
import com.example.To_DoList.TaskList.TaskListDTO;

public interface TaskListMapper {
    TaskListDTO toDTO(TaskList taskList);

    TaskList toTaskListEntity(TaskListDTO taskListDTO);
}
