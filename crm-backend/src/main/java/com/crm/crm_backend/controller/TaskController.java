package com.crm.crm_backend.controller;

import com.crm.crm_backend.model.Task;
import com.crm.crm_backend.service.TaskService;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // CREATE
    @PostMapping
    public Task createTask(@RequestBody Task task,
                           HttpServletRequest request) {

        String userEmail = (String) request.getAttribute("userEmail");

        return taskService.createTask(task, userEmail);
    }

    // GET ALL
    @GetMapping
    public List<Task> getAllTasks(HttpServletRequest request) {

        String userEmail = (String) request.getAttribute("userEmail");
        String role = (String) request.getAttribute("userRole");

        return taskService.getAllTasks(userEmail, role);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,
                           @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }
}