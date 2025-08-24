package com.mycompany.main.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mycompany.main.SpringBootWebApp1Application;
import com.mycompany.main.entity.User;
import com.mycompany.main.service.EmailService;
import com.mycompany.main.service.UserServices;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class MyController {

    private final SpringBootWebApp1Application springBootWebApp1Application;
	
	@Autowired
	private UserServices userService;
	
	@Autowired
	private EmailService emailService;

    MyController(SpringBootWebApp1Application springBootWebApp1Application) {
        this.springBootWebApp1Application = springBootWebApp1Application;
    }
	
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
	public String submitLoginForm(@ModelAttribute("user") User user,Model model,HttpSession session) {
		
		User userDb = userService.loginUser(user.getEmail(), user.getPassword());
		if(userDb != null && userDb.getPassword().equals(user.getPassword())) {
			model.addAttribute("modelName", userDb.getName());
			
			//send otp to your mail
			String otp = emailService.sendOtpEmail(user.getEmail());
			session.setAttribute("actualotp", otp);
			model.addAttribute("SuccessOtp","otp is send to your email");
			
			//returning the otp validate page
			return "otp";
		}
		else {
			
			//if enter error mail or password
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
	
	@PostMapping("/verify-Otp")
	public String validateOtp(@RequestParam("otp") String enteredotp,HttpSession session,Model model) {
		String actualotp = (String) session.getAttribute("actualotp");
		
		System.out.println("Entered"+ enteredotp);
		System.out.println("Actual"+ actualotp);
		
		if(enteredotp != null && enteredotp.equals(actualotp)) {
			return "profile";
		}
		else {
			model.addAttribute("ErrorOTP","Invalid OTP,enter correct OTP");
			return "otp";
		}
		
		
	}
}
