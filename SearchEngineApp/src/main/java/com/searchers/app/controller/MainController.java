package com.searchers.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class MainController {
    
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }
    
	/*
	 * @GetMapping("/register") public String registerPage() { return "register"; }
	 */
    
    @GetMapping("/main")
    public String home(Authentication auth) {
        if (auth != null && auth.getAuthorities().toString().contains("ROLE_ADMIN")) {
            return "redirect:/admin/dashboard";
        }
        return "redirect:/user/dashboard";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
    	session.invalidate();
        return "redirect:/";
    }
    
    
  
    	
    
}