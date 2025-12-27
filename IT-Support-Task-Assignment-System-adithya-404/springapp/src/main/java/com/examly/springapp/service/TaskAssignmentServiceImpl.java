package com.examly.springapp.service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {

    private final List<TaskAssignment> assignments = new ArrayList<>();
    
    @Autowired
    private TaskAssignmentRepository taskAssignmentRepository;

    @Override
    public TaskAssignment assignTask(TaskAssignment assignment) {
        assignments.add(assignment);
        return assignment;
    }

    @Override
    public List<TaskAssignment> getAllAssignments() {
        return assignments;
    }
    
    @Override
    public List<TaskAssignment> getAssignmentsByUserId(Long userId) {
        return taskAssignmentRepository.findByUserId(userId);
    }
}
