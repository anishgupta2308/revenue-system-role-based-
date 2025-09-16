package com.searchers.app.controller;

import com.searchers.app.entity.Storage;
import com.searchers.app.repository.StorageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private StorageRepository storageRepo;
    
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("storage", new Storage());
        return "user_add";
    }
    
    @PostMapping("/add")
    public String saveForm(@ModelAttribute Storage storage, Authentication auth) {
        storage.setCreatedBy(auth.getName());
        storageRepo.save(storage);
        return "redirect:/user/dashboard";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        String currentUser = auth.getName();
        model.addAttribute("records", storageRepo.findByCreatedBy(currentUser));
        return "user_dashboard";
    }
    
    @PostMapping("/search")
    public String search(@RequestParam String keyword, Authentication auth, Model model) {
        String currentUser = auth.getName();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            model.addAttribute("records", storageRepo.findByCreatedBy(currentUser));
            model.addAttribute("error", "Please enter a search keyword");
        } else {
            List<Storage> results = storageRepo.searchByCreatedByAndKeyword(currentUser, keyword.trim());
            model.addAttribute("records", results);
            model.addAttribute("searchKeyword", keyword);
            if (results.isEmpty()) {
                model.addAttribute("error", "No records found for: " + keyword);
            }
        }
        
        return "user_dashboard";
    }
}
