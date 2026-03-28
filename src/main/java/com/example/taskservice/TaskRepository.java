package com.example.taskservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserIdAndStatus(Long userId, TaskStatus status);

    @Query("SELECT t FROM Task t WHERE t.userId = :userId AND t.status IN :statuses ORDER BY t.deadline ASC")
    List<Task> findByUserIdAndStatusesOrderByDeadline(@Param("userId") Long userId, @Param("statuses") List<TaskStatus> statuses);
}
