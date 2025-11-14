package com.todo.todo_mgmt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.todo.todo_mgmt.entity.Task;
import com.todo.todo_mgmt.services.TaskService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tasks", service.getAllTasks());
        model.addAttribute("newTask", new Task());
        return "index.html";  
    }

    @PostMapping("/add")
    public String addTask(@ModelAttribute("newTask") Task task) {
        if (!task.getTitle().isBlank())
            service.saveTask(task);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
        return "redirect:/";
    }

    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        service.toggleStatus(id);
        return "redirect:/";
    }
}
