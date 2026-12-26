package br.com.vegh.tracker.model;

import java.time.LocalDateTime;

public class Task {
    private final long id;
    private final String title;
    private final String description;
    private final Priority priority;
    private final LocalDateTime createdAt;
    private Status status;

    public Task(long id, String title, String description, Priority priority, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.createdAt = createdAt;
        this.status = Status.TODO;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void markAsDone() {
        status = Status.DONE;
    }
}
