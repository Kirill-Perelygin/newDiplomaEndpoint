package com.example.taskservice;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column
    private String tip;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;

    @Column
    private Boolean shuttable;

    @Column(nullable = false)
    private LocalDateTime deadline;

    @Column(nullable = false)
    private Long userId;

    // Constructors, getters, setters

    public Task() {}

    public Task(String title, String tip, TaskStatus status, Boolean shuttable, LocalDateTime deadline, Long userId) {
        this.title = title;
        this.tip = tip;
        this.status = status;
        this.shuttable = shuttable;
        this.deadline = deadline;
        this.userId = userId;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public Boolean getShuttable() { return shuttable; }
    public void setShuttable(Boolean shuttable) { this.shuttable = shuttable; }

    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
