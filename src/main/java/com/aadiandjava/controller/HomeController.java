package com.aadiandjava.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	//localhost:8080/
	@GetMapping({"/home","/"})
	public String homePage() {
		return "home";
	}
}
