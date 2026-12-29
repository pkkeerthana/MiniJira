package com.example.miniTracker.repositories;

import com.example.miniTracker.entity.Task;
import com.example.miniTracker.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    long countByProjectIdAndStatusNot(Long ProjectId, TaskStatus status);
}
