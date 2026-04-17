package com.crm.crm_backend.service;

import com.crm.crm_backend.model.Task;
import com.crm.crm_backend.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // CREATE
    public Task createTask(Task task, String userEmail) {
        task.setAssignedTo(userEmail);
        return taskRepository.save(task);
    }

    // GET ALL (ROLE-BASED)
    public List<Task> getAllTasks(String userEmail, String role) {

        List<Task> allTasks = taskRepository.findAll();

        if ("ADMIN".equalsIgnoreCase(role)) {
            return allTasks;
        }

        return allTasks.stream()
                .filter(t -> userEmail.equals(t.getAssignedTo()))
                .collect(Collectors.toList());
    }

    // UPDATE
    public Task updateTask(Long id, Task updatedTask) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setDueDate(updatedTask.getDueDate());
        task.setPriority(updatedTask.getPriority());
        task.setStatus(updatedTask.getStatus());

        return taskRepository.save(task);
    }

    // DELETE
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}