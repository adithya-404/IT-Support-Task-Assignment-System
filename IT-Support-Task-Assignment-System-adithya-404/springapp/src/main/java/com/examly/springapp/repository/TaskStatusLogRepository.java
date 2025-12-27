package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

@Repository
public interface TaskStatusLogRepository extends JpaRepository<TaskStatusLog, Long> {
    
    @Query("SELECT t FROM TaskStatusLog t WHERE t.oldStatus = :oldStatus")
    List<TaskStatusLog> findByOldStatus(@Param("oldStatus") String oldStatus);
}
