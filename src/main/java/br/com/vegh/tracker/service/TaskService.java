package br.com.vegh.tracker.service;

import br.com.vegh.tracker.exception.TaskNotFoundException;
import br.com.vegh.tracker.model.Priority;
import br.com.vegh.tracker.model.Status;
import br.com.vegh.tracker.model.Task;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    public Task addTask(String title, String description, Priority priority) {
        Task task = new Task(nextId++, title, description, priority, LocalDateTime.now());
        tasks.add(task);
        return task;
    }

    public List<Task> listAll() {
        return List.copyOf(tasks);
    }

    public Task findById(long id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public List<Task> filterByStatus(Status status) {
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .toList();
    }

    public Task markAsDone(long id) {
        Task task = findById(id);
        task.markAsDone();
        return task;
    }

    public boolean deleteTask(long id) {
        return tasks.removeIf(task -> task.getId() == id);
    }
}
