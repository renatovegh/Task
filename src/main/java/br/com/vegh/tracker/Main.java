package br.com.vegh.tracker;

import br.com.vegh.tracker.exception.TaskNotFoundException;
import br.com.vegh.tracker.model.Priority;
import br.com.vegh.tracker.model.Status;
import br.com.vegh.tracker.model.Task;
import br.com.vegh.tracker.service.TaskService;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private final Scanner scanner;
    private final TaskService taskService;

    public Main(Scanner scanner, TaskService taskService) {
        this.scanner = scanner;
        this.taskService = taskService;
    }

    public static void main(String[] args) {
        new Main(new Scanner(System.in), new TaskService()).run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            showMenu();
            switch (scanner.nextLine().trim()) {
                case "1" -> addTask();
                case "2" -> printTasks(taskService.listAll());
                case "3" -> filterTasks();
                case "4" -> markTaskAsDone();
                case "5" -> deleteTask();
                case "0" -> running = false;
                default -> System.out.println("Opção inválida.");
            }
        }
        System.out.println("Até logo!");
    }

    private void showMenu() {
        System.out.println("""

                === Dev Task Tracker ===
                1. Adicionar tarefa
                2. Listar tarefas
                3. Filtrar por status
                4. Marcar tarefa como concluída
                5. Remover tarefa
                0. Sair
                Escolha uma opção:""");
    }

    private void addTask() {
        System.out.print("Título: ");
        String title = scanner.nextLine().trim();
        System.out.print("Descrição: ");
        String description = scanner.nextLine().trim();

        Priority priority = readEnum("Prioridade (LOW, MEDIUM, HIGH): ", Priority.class);
        if (priority == null) {
            return;
        }

        Task task = taskService.addTask(title, description, priority);
        System.out.println("Tarefa adicionada com ID " + task.getId() + ".");
    }

    private void filterTasks() {
        Status status = readEnum("Status (TODO, IN_PROGRESS, DONE): ", Status.class);
        if (status != null) {
            printTasks(taskService.filterByStatus(status));
        }
    }

    private void markTaskAsDone() {
        Long id = readId();
        if (id == null) {
            return;
        }
        try {
            taskService.markAsDone(id);
            System.out.println("Tarefa marcada como concluída.");
        } catch (TaskNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void deleteTask() {
        Long id = readId();
        if (id == null) {
            return;
        }
        if (taskService.deleteTask(id)) {
            System.out.println("Tarefa removida.");
        } else {
            System.out.println("Tarefa com ID " + id + " não encontrada.");
        }
    }

    private Long readId() {
        System.out.print("ID da tarefa: ");
        try {
            return Long.parseLong(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            System.out.println("ID inválido.");
            return null;
        }
    }

    private <T extends Enum<T>> T readEnum(String prompt, Class<T> enumType) {
        System.out.print(prompt);
        try {
            return Enum.valueOf(enumType, scanner.nextLine().trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            System.out.println("Valor inválido.");
            return null;
        }
    }

    private void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }
        tasks.forEach(task -> System.out.printf(
                "#%d | %s | %s | %s | %s | %s%n",
                task.getId(),
                task.getTitle(),
                task.getPriority(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getDescription()
        ));
    }
}
