package com.mycontainer;

import java.time.LocalDateTime;

public class Container {
    private String name;
    private String status; 
    private String createdTime;

    // Normal constructor
    public Container(String name) {
        this.name = name;
        this.status = "created";
        this.createdTime = LocalDateTime.now().toString();
    }

    // Constructor for reloading from persistence
    public Container(String name, String status, String createdTime) {
        this.name = name;
        this.status = status;
        this.createdTime = createdTime;
    }

    public String getName() { return name; }
    public String getStatus() { return status; }
    public String getCreatedTime() { return createdTime; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Container{name='" + name + "', status='" + status + "', createdTime='" + createdTime + "'}";
    }
}
