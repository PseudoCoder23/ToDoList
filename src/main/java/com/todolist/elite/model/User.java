package com.todolist.elite.model;

import jakarta.persistence.*;

/**
 * Entity representing an application user.
 *
 * <p>Maps to the {@code users} table in the database and holds
 * authentication and authorization information for a single user.</p>
 */
@Entity
@Table(name = "users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "username", unique = true, nullable = false)
	String username;

	@Column(name = "password", nullable = false)
	String password;

	@Column(name = "email", unique = true, nullable = false)
	String email;

	@Column(name = "roles", nullable = false)
	String roles;

	/** Default no-args constructor required by JPA. */
	public User() {}

	/**
	 * Constructs a new {@code User} with all fields.
	 *
	 * @param username the unique username of the user
	 * @param password the hashed password of the user
	 * @param email    the unique email address of the user
	 * @param roles    the comma-separated roles assigned to the user
	 */
	public User(String username, String password, String email, String roles) {
		this.username = username;
		this.password = password;
		this.email = email;
		this.roles = roles;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getRoles() { return roles; }
	public void setRoles(String roles) { this.roles = roles; }

	@Override
	public String toString() {
		return "User{id=" + id + ", username='" + username + "', email='" + email + "', roles='" + roles + "'}";
	}
}
