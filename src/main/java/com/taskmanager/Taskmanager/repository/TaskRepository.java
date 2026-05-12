package com.taskmanager.Taskmanager.repository;

import com.taskmanager.Taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // No code needed — JPA gives you all CRUD methods for free
}
