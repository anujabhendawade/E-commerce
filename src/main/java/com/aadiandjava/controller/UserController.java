package com.aadiandjava.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.aadiandjava.entity.User;
import com.aadiandjava.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UserController {
	
	@Autowired
	UserService userService;

	@GetMapping("/user-registration")
	public String getUserRegistrationPage(Model model) {
		
		model.addAttribute("user", new User());
		return "user/registration";
	}
	
	@GetMapping("/user-login")
	public String userLogin() {
		
		return "user/login";
	}
	
	@GetMapping("/user-dashboard")
	public String userDashboard(HttpSession httpSession,Model model) {
		
		User user =  (User)httpSession.getAttribute("loggedInUser");
		
		if(user==null) {
			
			return "user/login";
		}
		model.addAttribute("user", user);
		return "user/dashboard";
	}
	@GetMapping("/user-logout")
	public String user_Logout(HttpSession session) {
		session.invalidate();
		return "redirect:/user-login";
	}
	
	@PostMapping("/process-user-login")
	public String processUserLogin(@RequestParam String email,@RequestParam String password,Model model,HttpSession httpSession) {
		
	User user =	userService.findByEmailAndPassword(email, password);
	if (user == null) {
		model.addAttribute("errorMsg", "Invalid Username or Password");
		return "user/login"; //UI page name

	}
	//currently user is login
	httpSession.setAttribute("loggedInUser", user);
	 
	return "redirect:/user-dashboard";
	
	}
	
	@PostMapping("/process-user-registratation")
	public String processUserRegistration(@Valid User user,BindingResult result,RedirectAttributes attributes) { 
		
	
		if(result.hasErrors()) {
			System.err.println(result);
			return "user/registration";
		}
		
		userService.saveUser(user);
		
		attributes.addFlashAttribute("successMsg", "User Registered Successfully..");
		
		return "redirect:/user-login";
	}
}
