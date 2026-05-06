package com.todolist.elite.error;

import com.todolist.elite.exception.GlobalExceptionHandler;
import com.todolist.elite.exception.ResourceNotFoundException;
import com.todolist.elite.repository.TaskRepository;
import com.todolist.elite.service.TaskService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GlobalExceptionHandlerTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        handler = new GlobalExceptionHandler();
    }

    @Test
    void getTaskById_NotFound_throwsResourceNotFoundException() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());
        ResourceNotFoundException ex = assertThrows(
                ResourceNotFoundException.class,
                () -> taskService.getTaskById(1L)
        );
        assertEquals("Task not found with id: 1", ex.getMessage());
    }

    @Test
    void handleResourceNotFound_returns404() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Task not found with id: 1");
        ResponseEntity<Map<String, String>> response = handler.handleResourceNotFound(ex);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Task not found with id: 1", response.getBody().get("error"));
    }

    @Test
    void handleIllegalArgument_returns400() {
        IllegalArgumentException ex = new IllegalArgumentException("Task already exists");
        ResponseEntity<Map<String, String>> response = handler.handleIllegalArgument(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Task already exists", response.getBody().get("error"));
    }

    @Test
    void handleUsernameNotFound_returns401() {
        UsernameNotFoundException ex = new UsernameNotFoundException("User not found: testuser");
        ResponseEntity<Map<String, String>> response = handler.handleUsernameNotFound(ex);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid username or password", response.getBody().get("error"));
    }

    @Test
    void handleConstraintViolation_returns400() {
        ConstraintViolation<?> violation = mock(ConstraintViolation.class);
        jakarta.validation.Path path = mock(jakarta.validation.Path.class);
        when(path.toString()).thenReturn("getTaskById.id");
        when(violation.getPropertyPath()).thenReturn(path);
        when(violation.getMessage()).thenReturn("Id cannot be null");
        ConstraintViolationException ex = new ConstraintViolationException(Set.of(violation));
        ResponseEntity<Map<String, String>> response = handler.handleConstraintViolation(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertTrue(response.getBody().containsKey("getTaskById.id"));
    }

    @Test
    void handleRuntimeException_returns500() {
        RuntimeException ex = new RuntimeException("Unexpected error");
        ResponseEntity<Map<String, String>> response = handler.handleRuntimeException(ex);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Internal server error", response.getBody().get("error"));
    }

    @Test
    void getTaskByTitle_NotFound_throwsResourceNotFoundException() {
        when(taskRepository.findByTitle("nonexistent")).thenReturn(Optional.empty());
        ResourceNotFoundException ex = assertThrows(
                ResourceNotFoundException.class,
                () -> taskService.getTaskByTitle("nonexistent")
        );
        assertEquals("Task not found with title: nonexistent", ex.getMessage());
    }
}
