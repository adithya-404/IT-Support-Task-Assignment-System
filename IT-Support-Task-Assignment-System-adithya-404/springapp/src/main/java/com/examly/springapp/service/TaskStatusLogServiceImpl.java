package com.examly.springapp.service;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

    @Autowired
    private TaskStatusLogRepository taskStatusLogRepository;

    @Override
    public TaskStatusLog addStatusLog(TaskStatusLog log) {
        return taskStatusLogRepository.save(log);
    }

    @Override
    public List<TaskStatusLog> getAllStatusLogs() {
        return taskStatusLogRepository.findAll();
    }

    @Override
    public TaskStatusLog getStatusLogById(Long id) {
        return taskStatusLogRepository.findById(id).orElse(null);
    }

    @Override
    public List<TaskStatusLog> getLogsByTask(Long taskId) {
        return taskStatusLogRepository.findAll().stream()
                .filter(log -> log.getTask() != null && taskId.equals(log.getTask().getId()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        return taskStatusLogRepository.findByOldStatus(oldStatus);
    }
}
