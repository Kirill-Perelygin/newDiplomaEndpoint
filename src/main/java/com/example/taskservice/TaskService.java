package com.example.taskservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public Optional<Task> getTopTaskForUser(Long userId) {
        // 1. Check for taskInWork
        List<Task> inWorkTasks = taskRepository.findByUserIdAndStatus(userId, TaskStatus.taskInWork);
        if (!inWorkTasks.isEmpty()) {
            // Select the one with smallest ID
            return inWorkTasks.stream().min(Comparator.comparing(Task::getId));
        }

        // 2. Check for taskReadyForWork
        List<Task> readyTasks = taskRepository.findByUserIdAndStatus(userId, TaskStatus.taskReadyForWork);
        if (!readyTasks.isEmpty()) {
            // Select with minimal timeToBeDone (closest deadline)
            return readyTasks.stream()
                    .min(Comparator.comparing(this::calculateTimeToBeDone).thenComparing(Task::getId));
        }

        // 3. Check for taskNew
        List<Task> newTasks = taskRepository.findByUserIdAndStatus(userId, TaskStatus.taskNew);
        if (!newTasks.isEmpty()) {
            // Select with minimal timeToBeDone
            return newTasks.stream()
                    .min(Comparator.comparing(this::calculateTimeToBeDone).thenComparing(Task::getId));
        }

        // 4. No tasks
        return Optional.empty();
    }

    private long calculateTimeToBeDone(Task task) {
        LocalDateTime now = LocalDateTime.now();
        return ChronoUnit.SECONDS.between(now, task.getDeadline());
    }

    public TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId().toString());
        response.setTitle(task.getTitle());
        if (task.getTip() != null && !task.getTip().isEmpty()) {
            response.setTip(task.getTip());
        }
        response.setStatus(task.getStatus().name());
        if (task.getShuttable() != null) {
            response.setShuttable(task.getShuttable());
        }
        return response;
    }
}
