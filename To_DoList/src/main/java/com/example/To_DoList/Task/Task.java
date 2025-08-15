package com.example.To_DoList.Task;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.To_DoList.TaskList.TaskList;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
public class Task {
    public Task(String title, String description, LocalDateTime dueDate, TaskStstus status, TaaskPriority priority,
            LocalDateTime createdAt, LocalDateTime updatedAt, TaskList taskList) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
        this.priority = priority;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.taskList = taskList;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable=false,updatable = false,unique=true)
    private UUID id;
    
    @Column(name = "title", nullable = false,updatable = true)
    private String title;
    
    @Column(name = "description", nullable = true, updatable = true)
    private String description;

    @Column(name = "due_date", nullable = true, updatable = true)
    private LocalDateTime dueDate;

   @Column(name = "status", nullable = false)
   private TaskStstus status;

   @Column(name = "priority", nullable = false)
   private TaaskPriority priority;
 
    @Column(name = "created_at", nullable = false, updatable = true )
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_list_id", nullable = false)
    private TaskList taskList;

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                ", status=" + status +
                ", priority=" + priority +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}