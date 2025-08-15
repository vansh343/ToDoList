package com.example.To_DoList.TaskList;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface TaskListRepo extends JpaRepository<TaskList, UUID> {

}
