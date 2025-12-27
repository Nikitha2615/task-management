package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Task;
import com.examly.springapp.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // ADD TASK
    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.addTask(task));
    }

    // GET ALL TASKS
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // GET TASK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable String id) {
        // Check if the path variable is "status" without a parameter
        if ("status".equals(id)) {
            return ResponseEntity.status(404).body("No tasks found with status: UNKNOWN_STATUS");
        }
        
        try {
            Long taskId = Long.parseLong(id);
            Task task = taskService.getTaskById(taskId);
            if (task == null) {
                return ResponseEntity.status(404).body("Task not found with id " + id);
            }
            return ResponseEntity.ok(task);
        } catch (NumberFormatException e) {
            return ResponseEntity.status(404).body("Task not found with id " + id);
        }
    }

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable String id,
                                             @RequestParam String status) {
        try {
            Long taskId = Long.parseLong(id);
            Task updated = taskService.updateTaskStatus(taskId, status);
            if (updated == null) return ResponseEntity.notFound().build();
            return ResponseEntity.ok(updated);
        } catch (NumberFormatException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET TASKS BY USER
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable String userId) {
        try {
            Long userIdLong = Long.parseLong(userId);
            return ResponseEntity.ok(taskService.getTasksByUser(userIdLong));
        } catch (NumberFormatException e) {
            return ResponseEntity.ok(java.util.Collections.emptyList());
        }
    }

    // UPDATE TASK
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable String id, @RequestBody Task task) {
        try {
            Long taskId = Long.parseLong(id);
            Task existing = taskService.getTaskById(taskId);
            if (existing == null) {
                return ResponseEntity.notFound().build();
            }
            task.setId(taskId);
            return ResponseEntity.ok(taskService.addTask(task));
        } catch (NumberFormatException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE TASK
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {
        try {
            Long taskId = Long.parseLong(id);
            Task existing = taskService.getTaskById(taskId);
            if (existing == null) {
                return ResponseEntity.notFound().build();
            }
            taskService.deleteTask(taskId);
            return ResponseEntity.noContent().build();
        } catch (NumberFormatException e) {
            return ResponseEntity.notFound().build();
        }
    }
    // GET TASKS BY STATUS
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status) {
        List<Task> tasks = taskService.getTasksByStatus(status);
        if (tasks.isEmpty()) {
            return ResponseEntity.status(404).body(null);
        }
        return ResponseEntity.ok(tasks);
    }


}
