package com.todo.todo_mgmt.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.todo.todo_mgmt.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // No extra methods needed for basic CRUD
}
