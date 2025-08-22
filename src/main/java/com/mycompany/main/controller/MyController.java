package com.mycompany.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.mycompany.main.entity.User;
import com.mycompany.main.service.UserServices;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class MyController {
	
	@Autowired
	private UserServices userService;
	
	@GetMapping("/regPage")
	public String openRegisterPage(Model model) {
		model.addAttribute("user",new User());
		return "register";
	}
	
	@PostMapping("/regFormSubmit")
	public String submitRegisterForm(@ModelAttribute("user") User user,Model model) {
		
		boolean status = userService.registerUser(user);
		if(status) {
			model.addAttribute("SuccessMsg","User registered Successfully");
		}
		else {
			model.addAttribute("ErrorMsg","User not registered");
		}
		return "register";
	}
	
	@GetMapping("/loginPage")
	public String openLoginPage(Model model) {
		model.addAttribute("user",new User());
		return "login";
	}
	
	@PostMapping("/loginFormSubmit")
	public String submitLoginForm(@ModelAttribute("user") User user,Model model) {
		User userDb = userService.loginUser(user.getEmail(), user.getPassword());
		if(userDb != null && userDb.getPassword().equals(user.getPassword())) {
			model.addAttribute("modelName", userDb.getName());
			return "profile";
		}
		else {
			model.addAttribute("ErrorLogin","Enter correct email and password");
			return "login";
		}	
	}
	
	@GetMapping("/logout")
	public String logoutUser(HttpServletRequest request) {
		HttpSession session = request.getSession();
		if(session != null) {
			session.invalidate();
		}
		return "login";
	}
}
