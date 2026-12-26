package com.paragcode.jobportal.controller;

import com.paragcode.jobportal.entity.Users;
import com.paragcode.jobportal.entity.UsersType;
import com.paragcode.jobportal.service.UsersService;
import com.paragcode.jobportal.service.UsersTypeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Controller
public class UsersController {

	private final UsersTypeService usersTypeService;
	private final UsersService usersService;

	@Autowired
	public UsersController(UsersTypeService usersTypeService, UsersService usersService) {
		this.usersTypeService = usersTypeService;
		this.usersService = usersService;
	}

	@GetMapping("/register")
    public String register(Model model) {
		List<UsersType> usersType = usersTypeService.getAll();
		model.addAttribute("getAllTypes", usersType);
		model.addAttribute("user", new Users());
		return "register";
	}

	@PostMapping("/register/new")
	public String userRegistration(@Valid Users user, Model model) {
		Optional<Users> optionalUser =  usersService.getUserByEmail(user.getEmail());
		//System.out.println("User :: " + user);
		if (optionalUser.isPresent()) {
			// user exists for the same email
			model.addAttribute("error", "Email already registered, try to login or register with another email.");
			List<UsersType> usersType = usersTypeService.getAll();
			model.addAttribute("getAllTypes", usersType);
			model.addAttribute("user", new Users());
			return "register";
		}

		usersService.addNew(user);
		return "dashboard";
	}

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@GetMapping("/logout")
	public String logout(HttpServletRequest request,
						 HttpServletResponse response) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication != null) {
			new SecurityContextLogoutHandler().logout(request, response, authentication);
		}
		return "redirect:/";
	}
}
