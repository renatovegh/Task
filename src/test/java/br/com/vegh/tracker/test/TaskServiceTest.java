package br.com.vegh.tracker.test;

import br.com.vegh.tracker.exception.TaskNotFoundException;
import br.com.vegh.tracker.model.Priority;
import br.com.vegh.tracker.model.Status;
import br.com.vegh.tracker.model.Task;
import br.com.vegh.tracker.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskServiceTest {
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void shouldCreateTaskWithTodoStatusAndCreationDate() {
        Task task = taskService.addTask("Write tests", "Cover task creation", Priority.HIGH);

        assertEquals(1, task.getId());
        assertEquals("Write tests", task.getTitle());
        assertEquals("Cover task creation", task.getDescription());
        assertEquals(Priority.HIGH, task.getPriority());
        assertEquals(Status.TODO, task.getStatus());
        assertNotNull(task.getCreatedAt());
    }

    @Test
    void shouldFilterTasksByStatus() {
        Task todoTask = taskService.addTask("Todo task", "", Priority.LOW);
        Task doneTask = taskService.addTask("Done task", "", Priority.MEDIUM);
        taskService.markAsDone(doneTask.getId());

        assertEquals(1, taskService.filterByStatus(Status.TODO).size());
        assertEquals(todoTask.getId(), taskService.filterByStatus(Status.TODO).get(0).getId());
        assertEquals(List.of(doneTask), taskService.filterByStatus(Status.DONE));
        assertTrue(taskService.filterByStatus(Status.IN_PROGRESS).isEmpty());
    }

    @Test
    void shouldMarkTaskAsDone() {
        Task task = taskService.addTask("Finish feature", "", Priority.MEDIUM);

        taskService.markAsDone(task.getId());

        assertEquals(Status.DONE, task.getStatus());
    }

    @Test
    void shouldDeleteTask() {
        Task task = taskService.addTask("Remove me", "", Priority.LOW);

        assertTrue(taskService.deleteTask(task.getId()));
        assertTrue(taskService.listAll().isEmpty());
        assertFalse(taskService.deleteTask(task.getId()));
    }

    @Test
    void shouldThrowWhenTaskIdDoesNotExist() {
        TaskNotFoundException exception = assertThrows(
                TaskNotFoundException.class,
                () -> taskService.findById(99)
        );

        assertTrue(exception.getMessage().contains("99"));
    }
}
