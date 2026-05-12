package com.taskmanager.Taskmanager.service;

import com.taskmanager.Taskmanager.model.Task;
import com.taskmanager.Taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;   // ← add this import

import java.util.List;
import java.util.Optional;

@Service                                          // ← add this annotation
public class TaskService {

    @Autowired
    private TaskRepository repo;

    public List<Task> getAll() {
        return repo.findAll();
    }

    public Optional<Task> getById(Long id) {
        return repo.findById(id);
    }

    public Task create(Task task) {
        return repo.save(task);
    }

    public Task update(Long id, Task updated) {
        return repo.findById(id).map(task -> {
            task.setTitle(updated.getTitle());
            task.setCompleted(updated.isCompleted());
            task.setDueDate(updated.getDueDate());   // ← add this line
            return repo.save(task);
        }).orElseThrow(() -> new RuntimeException("Task not found: " + id));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
}