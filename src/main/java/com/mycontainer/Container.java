package com.mycontainer;

import java.time.LocalDateTime;
import java.util.UUID;

public class Container {
    private String name;
    private String id;
    private String status;
    private LocalDateTime createdAt; // ✅ use createdAt everywhere

    // Normal constructor (used when creating new container)
    public Container(String name) {
        this.name = name;
        this.id = UUID.randomUUID().toString(); // generate unique ID
        this.status = "created";
        this.createdAt = LocalDateTime.now();   // record creation time
    }

    // Extra constructor (used when reloading from PersistenceManager)
    public Container(String name, String status, String createdAt) {
        this.name = name;
        this.id = UUID.randomUUID().toString(); // regenerate ID
        this.status = status;
        this.createdAt = LocalDateTime.parse(createdAt); // parse string to LocalDateTime
    }

    // --- Getters ---
    public String getName() { return name; }
    public String getId() { return id; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // --- Setters ---
    public void setStatus(String status) { this.status = status; }
}