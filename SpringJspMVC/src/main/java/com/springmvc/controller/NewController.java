package com.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class NewController {
	@GetMapping("/")
	public String navigateOnWelcomePage() {
		return "welcome";
		
	}
	@GetMapping("/login")
	public String loginMsg(Model model) {
		model.addAttribute("msg", "WOhhh Nice Buddy");
		return "login";
		
	}
	
	
}
