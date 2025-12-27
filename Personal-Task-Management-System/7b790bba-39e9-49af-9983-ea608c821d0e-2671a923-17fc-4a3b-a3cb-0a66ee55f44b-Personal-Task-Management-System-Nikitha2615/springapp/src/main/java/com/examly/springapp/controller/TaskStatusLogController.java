package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;

@RestController

@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    @Autowired
    private TaskStatusLogService service;

    @PostMapping
    public ResponseEntity<TaskStatusLog> add(@RequestBody TaskStatusLog log) {
        return new ResponseEntity<>(service.add(log), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(service.getByTask(taskId));
    }
    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = service.getByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return ResponseEntity.status(204).body("No logs found with oldStatus: " + oldStatus);
        }
        return ResponseEntity.ok(logs);
    }
    
}

