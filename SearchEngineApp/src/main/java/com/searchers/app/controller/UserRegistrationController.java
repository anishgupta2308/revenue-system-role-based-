package com.searchers.app.controller;

import com.searchers.app.entity.User;
import com.searchers.app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserRegistrationController {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    
    
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        try {
            
            if (userRepository.findByUsername(user.getUsername()).isPresent()) {
                model.addAttribute("error", "Username already exists! Please choose a different username.");
                model.addAttribute("user", user); // Keep form data
                return "register";
            }
            
          
            if (user.getPassword() == null || user.getPassword().length() < 4) {
                model.addAttribute("error", "Password must be at least 4 characters long.");
                model.addAttribute("user", user);
                return "register";
            }
            
            
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("ROLE_USER"); // Default role for new users
            
            
            userRepository.save(user);
            
            model.addAttribute("success", "User '" + user.getUsername() + "' registered successfully! You can now login.");
            return "login"; // Redirect to login page after successful registration
            
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            model.addAttribute("user", user);
            return "register";
        }
    }
    
    
    @GetMapping("/admin/users")
    public String showAllUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin_users";
    }
}