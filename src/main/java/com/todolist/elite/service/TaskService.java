package com.todolist.elite.service;

import com.todolist.elite.exception.ResourceNotFoundException;
import com.todolist.elite.model.Task;
import com.todolist.elite.repository.TaskRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;

/**
 * Service layer for managing {@link Task} entities.
 */
@Validated
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(@NotNull(message = "Task cannot be null") Task task) {
        logger.info("Attempting to create task with title: {}", task.getTitle());
        if (taskRepository.findByTitle(task.getTitle()).isPresent()) {
            logger.error("Error: task already exists with title: {}", task.getTitle());
            throw new IllegalArgumentException("Task already exists");
        }
        try {
            Task savedTask = taskRepository.save(task);
            logger.info("Task correctly saved with id: {}", savedTask.getId());
            return savedTask;
        } catch (Exception e) {
            logger.error("Error during the saving of the task", e);
            throw new RuntimeException("Internal error during the saving of the task");
        }
    }

    public Task getTaskById(@NotNull(message = "Id cannot be null") Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    public Task getTaskByTitle(
            @NotNull(message = "Title cannot be null")
            @NotBlank(message = "Title cannot be blank")
            String title) {
        return taskRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with title: " + title));
    }

    public List<Task> getAllTasks() {
        if (taskRepository.findAll().isEmpty()) return List.of();
        return taskRepository.findAll();
    }

    public Task updateTask(@NotNull(message = "Task cannot be null") Task task) {
        Task taskToUpdate = taskRepository.findByTitle(task.getTitle())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with title: " + task.getTitle()));
        taskToUpdate.setTitle(task.getTitle());
        taskToUpdate.setDescription(task.getDescription());
        taskToUpdate.setCompleted(task.isCompleted());
        taskToUpdate.setDueDate(task.getDueDate());
        return taskRepository.save(taskToUpdate);
    }

    public void deleteTask(@NotNull(message = "Task cannot be null") Task task) {
        if (taskRepository.findByTitle(task.getTitle()).isEmpty()) {
            throw new ResourceNotFoundException("Task not found with title: " + task.getTitle());
        }
        taskRepository.delete(task);
    }

    public List<Task> getPendingTasks() {
        return getAllTasks().stream().filter(task -> !task.isCompleted()).toList();
    }

    public List<Task> getCompletedTasks() {
        return getAllTasks().stream().filter(Task::isCompleted).toList();
    }

    public List<Task> getTodayTasks() {
        return getAllTasks().stream()
                .filter(task -> !task.isCompleted())
                .filter(task -> task.getDueDate().isEqual(LocalDate.now()))
                .toList();
    }
}
