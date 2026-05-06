package com.todolist.elite.exception;

/**
 * Exception thrown when a requested resource is not found in the system.
 *
 * <p>Handled by {@link GlobalExceptionHandler} which returns an HTTP 404 response.</p>
 */
public class ResourceNotFoundException extends RuntimeException {

	/**
	 * Constructs a new {@code ResourceNotFoundException} with the given message.
	 *
	 * @param message description of the missing resource
	 */
	public ResourceNotFoundException(String message) {
		super(message);
	}
}
