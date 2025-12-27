package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.TaskAssignment;

public interface TaskAssignmentService {
    
    TaskAssignment addAssignment(TaskAssignment assignment);
    
    List<TaskAssignment> getAllAssignments();
    
    TaskAssignment getAssignmentById(Long id);
    
    List<TaskAssignment> getAssignmentsByUser(Long userId);
}
