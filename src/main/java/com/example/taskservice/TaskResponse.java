package com.example.taskservice;

public class TaskResponse {

    private String id;
    private String title;
    private String tip;
    private String status;
    private Boolean shuttable;

    public TaskResponse() {}

    public TaskResponse(String id, String title, String tip, String status, Boolean shuttable) {
        this.id = id;
        this.title = title;
        this.tip = tip;
        this.status = status;
        this.shuttable = shuttable;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getShuttable() { return shuttable; }
    public void setShuttable(Boolean shuttable) { this.shuttable = shuttable; }
}
