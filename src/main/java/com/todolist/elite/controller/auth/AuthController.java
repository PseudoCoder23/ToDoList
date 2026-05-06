package com.todolist.elite.controller.auth;

import com.todolist.elite.model.User;
import com.todolist.elite.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

/**
 * Handles registration of new users.
 */
@Controller
@RequestMapping("/register")
public class AuthController {

	private final UserService userService;

	@Autowired
	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping
	public String showRegisterPage(Model model) {
		model.addAttribute("user", new User("", "", "", "USER"));
		return "register";
	}

	@PostMapping
	public ModelAndView registerUser(@ModelAttribute("user") User user, Model viewModel) {
		try {
			userService.addUser(user);
			return new ModelAndView("redirect:/login");
		} catch (RuntimeException ex) {
			return new ModelAndView("redirect:/register");
		}
	}
}
