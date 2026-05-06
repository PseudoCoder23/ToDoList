package com.todolist.elite.controller;

import com.todolist.elite.model.User;
import com.todolist.elite.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing {@link User} resources.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	@Autowired
	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/all")
	public ResponseEntity<Iterable<User>> getAllUsers() {
		try { return ResponseEntity.ok(userService.getAllUsers()); }
		catch (Exception e) { return ResponseEntity.notFound().build(); }
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable(name = "id") Long id) {
		try { return ResponseEntity.ok(userService.getUserById(id)); }
		catch (Exception e) { return ResponseEntity.notFound().build(); }
	}

	@GetMapping("/username/{username}")
	public ResponseEntity<User> getUseByUsername(@PathVariable(name = "username") String username) {
		try { return ResponseEntity.ok(userService.getUserByUsername(username)); }
		catch (Exception e) { return ResponseEntity.notFound().build(); }
	}

	@GetMapping("/email/{email}")
	public ResponseEntity<User> getUserByEmail(@PathVariable(name = "email") String email) {
		try { return ResponseEntity.ok(userService.getUserByEmail(email)); }
		catch (Exception e) { return ResponseEntity.notFound().build(); }
	}

	@PutMapping("/update")
	public ResponseEntity<String> updateUser(@RequestBody User user) {
		try { return ResponseEntity.ok("User: " + userService.updateUser(user).getUsername() + " updated successfully"); }
		catch (Exception e) { return ResponseEntity.badRequest().body(e.getLocalizedMessage()); }
	}

	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteUser(@RequestBody User user) {
		try {
			userService.deleteUser(user);
			return ResponseEntity.ok("User: " + user.getUsername() + " deleted successfully");
		} catch (Exception e) { return ResponseEntity.badRequest().body(e.getLocalizedMessage()); }
	}
}
