package br.com.vegh.tracker.exception;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(long id) {
        super("Tarefa com ID " + id + " não encontrada.");
    }
}
