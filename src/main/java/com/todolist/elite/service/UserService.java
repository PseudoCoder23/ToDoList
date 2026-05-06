package com.todolist.elite.service;

import com.todolist.elite.exception.ResourceNotFoundException;
import com.todolist.elite.model.User;
import com.todolist.elite.repository.UserRepository;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for managing {@link User} entities.
 */
@Service
public class UserService {

	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;

	@Autowired
	public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public User addUser(@NotNull(message = "User cannot be null") User user) {
		if (userRepository.findByUsername(user.getUsername()).isPresent())
			throw new IllegalArgumentException("Username already exists");
		if (userRepository.findByEmail(user.getEmail()).isPresent())
			throw new IllegalArgumentException("Email already exists");
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRoles("ROLE_USER");
		return userRepository.save(user);
	}

	public User getUserByUsername(@NotNull(message = "Username cannot be null") @NotBlank(message = "Username cannot be blank") String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
	}

	public User getUserByEmail(@NotNull(message = "Email cannot be null") @NotBlank(message = "Email cannot be blank") @Email(message = "Email should be valid") String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
	}

	public User getUserById(@NotNull(message = "Id cannot be null") Long id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
	}

	public User updateUser(@NotNull(message = "User cannot be null") User user) {
		if (userRepository.findByUsername(user.getUsername()).isEmpty())
			throw new ResourceNotFoundException("User not found with username: " + user.getUsername());
		return userRepository.save(user);
	}

	public void deleteUser(@NotNull(message = "User cannot be null") User user) {
		if (userRepository.findByUsername(user.getUsername()).isEmpty())
			throw new ResourceNotFoundException("User not found with username: " + user.getUsername());
		userRepository.delete(user);
	}

	public List<User> getAllUsers() {
		if (userRepository.findAll().isEmpty())
			throw new ResourceNotFoundException("No users found");
		return userRepository.findAll();
	}
}
