package com.todo.todo_mgmt.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.todo.todo_mgmt.entity.Task;
import com.todo.todo_mgmt.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repo;

    // Get all tasks
    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    // Save a single task
    public Task saveTask(Task task) {
        return repo.save(task); // save() for single task
    }

    // Delete a task by ID
    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    // Toggle completion status
    public void toggleStatus(Long id) {
        Optional<Task> optionalTask = repo.findById(id);

        if (optionalTask.isPresent()) {
            Task t = optionalTask.get();
            t.setCompleted(!t.isCompleted());
            repo.save(t);
        } else {
            throw new RuntimeException("Task not found with ID: " + id);
        }
    }
}
