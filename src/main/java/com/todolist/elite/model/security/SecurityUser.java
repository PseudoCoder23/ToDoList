package com.todolist.elite.model.security;

import com.todolist.elite.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;

/**
 * Spring Security adapter for the {@link User} domain model.
 *
 * <p>Implements {@link UserDetails} to bridge the application's {@link User}
 * entity with Spring Security's authentication and authorization mechanism.</p>
 */
public class SecurityUser implements UserDetails {

	private final User user;

	/**
	 * Constructs a {@code SecurityUser} wrapping the given {@link User}.
	 *
	 * @param user the domain user to wrap
	 */
	public SecurityUser(User user) {
		this.user = user;
	}

	/**
	 * Returns the authorities granted to the user.
	 *
	 * @return a collection of granted authorities derived from the user's roles
	 */
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Arrays.stream(user.getRoles().split(","))
				.map(SimpleGrantedAuthority::new)
				.toList();
	}

	/** @return the password used to authenticate the user */
	@Override
	public String getPassword() { return user.getPassword(); }

	/** @return the username used to authenticate the user */
	@Override
	public String getUsername() { return user.getUsername(); }
}
