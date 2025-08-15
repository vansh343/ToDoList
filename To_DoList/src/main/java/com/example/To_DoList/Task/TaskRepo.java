package com.example.To_DoList.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepo extends JpaRepository<Task, UUID> {
   List<Task> findByTaskListId(UUID id);
   Optional<Task> findByTaskListIdAndId(UUID taskListId, UUID id);
}
