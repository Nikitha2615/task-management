package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {
    
    @Autowired
    private TaskAssignmentRepository repository;
    
    @Override
    public TaskAssignment addAssignment(TaskAssignment assignment) {
        return repository.save(assignment);
    }
    
    @Override
    public List<TaskAssignment> getAllAssignments() {
        return repository.findAll();
    }
    
    @Override
    public TaskAssignment getAssignmentById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public List<TaskAssignment> getAssignmentsByUser(Long userId) {
        return repository.findByAssignedUserId(userId);
    }
}
