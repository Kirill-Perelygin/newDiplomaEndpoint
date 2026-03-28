package com.example.taskservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/task")
    public ResponseEntity<?> getTask(Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof UserDetails)) {
            return ResponseEntity.status(401).body(new ErrorResponse("unauthorized", "Authentication failed"));
        }
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Long userId = Long.valueOf(userDetails.getUsername());

        Optional<Task> taskOpt = taskService.getTopTaskForUser(userId);
        if (taskOpt.isPresent()) {
            TaskResponse response = taskService.toResponse(taskOpt.get());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.ok().build();
        }
    }
}
