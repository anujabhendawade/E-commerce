package com.aadiandjava.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.aadiandjava.entity.Product;
import com.aadiandjava.entity.AdminUser;
import com.aadiandjava.service.AdminService;
import com.aadiandjava.service.ProductService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class AdminController {

	@Autowired
	AdminService adminService;
	@Autowired
	ProductService productService;

	@GetMapping("/admin-registration")
	public String registrationForm(Model model) {

		AdminUser user = new AdminUser();
		user.setUsername("admin");
		model.addAttribute("adminuser", user);
		return "admin/registration";
	}
	@GetMapping("/main-registration")
	public String getMainRegistrationPage() {
		
		return "main-registration";
	}
	
	@GetMapping("/main-login")
	public String getMainLoginPage() {
		
		return "main-login";
	}

	@GetMapping("/admin-login")
	public String loginForm(Model model) {
		
		model.addAttribute("adminuser", new AdminUser());


		return "admin/login";
	}

	@GetMapping("/admin-dashboard")
	public String adminDashboard(HttpSession httpSession,Model model) {
		AdminUser user = (AdminUser) httpSession.getAttribute("loggedInUser");
		if(user !=null) {
			model.addAttribute("user", user);
			List<Product> products= productService.getAllProducts();
			 model.addAttribute("totalProducts", products.size());
			return "admin/dashboard";
		}
		 
		return "redirect:/admin-login";
				
		
	}
	
	@GetMapping("/admin-profile")
	public String getAdminProfile(HttpSession httpSession,Model model) {
		AdminUser user = (AdminUser)httpSession.getAttribute("loggedInUser");
		if(user !=null) {
			
			model.addAttribute("user", user);
			return "admin/profile";
					
		}
		return "redirect:/admin-login";
	}
	@GetMapping("/logout")
	public String logoutUser(HttpSession session) {
		//user currently logged out..
		session.invalidate();
		
		return "redirect:/admin-login";
	}

	@PostMapping("/process-admin-login")
	public String process_Login(@RequestParam String username, @RequestParam String password, Model model,HttpSession httpSession) {
		System.err.println(username);
		System.err.println(password);
		AdminUser user = adminService.loginAdmin(username, password);
		if (user == null) {
			model.addAttribute("errorMsg", "Invalid Username or Password");
			return "admin/login"; //UI page name

		}
		//currently user is login
		httpSession.setAttribute("loggedInUser", user);
		System.err.println(user);

		return "redirect:/admin-dashboard"; //URL pattern end point
	}

	@PostMapping("/process-admin-registratation")
	public String process_Registration(@ModelAttribute("adminuser")  @Valid AdminUser user, BindingResult result, RedirectAttributes attributes,Model model) {

		if (result.hasErrors()) {
			System.err.println(result);
		
			return "admin/registration";
		}

		adminService.registerAdmin(user);

		attributes.addFlashAttribute("successMsg", "Registration Sucess✅✅ Please Login Now!");

		return "redirect:/admin-login";
	}
}
