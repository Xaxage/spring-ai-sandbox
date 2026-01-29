package com.xaxage.springaisandbox.tools.action;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TaskManagementTools {

    public record TaskResult(
            Long TaskId,
            String title,
            String status,
            String assignee,
            String message
    ) {
    }

    public enum TaskStatus {
        PENDING, IN_PROGRESS, COMPLETED, CANCELLED
    }

    public record Task(
            Long id,
            String title,
            String description,
            String assignee,
            TaskStatus status
    ) {
    }

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong taskIdGenerator = new AtomicLong(1);

    @Tool(description = "Create a new task with title, description and assignee")
    public TaskResult createTask(String title, String description, String assignee) {
        Long taskId = taskIdGenerator.getAndIncrement();
        Task task = new Task(taskId, title, description, assignee, TaskStatus.PENDING);
        tasks.put(taskId, task);

        return new TaskResult(
                taskId,
                title,
                "PENDING",
                assignee,
                "Task created successfully and assigned to " + assignee
        );
    }

    @Tool(description = "Update task status by task ID")
    public TaskResult updateStatus(Long taskId, TaskStatus status) {
        Task existingTask = tasks.get(taskId);
        if (existingTask == null) {
            return new TaskResult(taskId, "", "ERROR", "", "Task not found");
        }

        Task updatedTask = new Task(existingTask.id(), existingTask.title(), existingTask.description(), existingTask.assignee(), status);
        tasks.put(taskId, updatedTask);
        return new TaskResult(
                taskId,
                updatedTask.title(),
                status.toString(),
                updatedTask.assignee(),
                "Task status updated to " + status
        );
    }

    @Tool(description = "Assign or reassign a task to a different person")
    public TaskResult assignTask(Long taskId, String newAssignee) {
        Task existingTask = tasks.get(taskId);
        if (existingTask == null) {
            return new TaskResult(taskId, "", "ERROR", "", "Task not found");
        }

        Task updatedTask = new Task(existingTask.id(), existingTask.title(), existingTask.description(), newAssignee, existingTask.status);
        tasks.put(taskId, updatedTask);

        return new TaskResult
                (taskId,
                        updatedTask.title(),
                        updatedTask.status().toString(),
                        newAssignee,
                        "Task assigned successfully to " + newAssignee
                );
    }
}