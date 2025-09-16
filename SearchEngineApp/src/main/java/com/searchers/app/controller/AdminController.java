package com.searchers.app.controller;

import com.searchers.app.repository.StorageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StorageRepository storageRepo;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("records", storageRepo.findAll());
        model.addAttribute("totalRecords", storageRepo.count());
        return "admin_dashboard";
    }

    @PostMapping("/search")
    public String search(@RequestParam(required = false) Integer id,
                        @RequestParam(required = false) String keyword,
                        @RequestParam(required = false) String searchType,
                        Model model) {
        List<com.searchers.app.entity.Storage> results = new ArrayList<>();
        
        try {
            if (id != null) {
                storageRepo.findById(id).ifPresent(results::add);
                if (results.isEmpty()) {
                    model.addAttribute("error", "No record found with ID: " + id);
                }
            } else if (keyword != null && !keyword.trim().isEmpty()) {
                switch (searchType != null ? searchType : "name") {
                    case "category":
                        results = storageRepo.findByCategoryContainingIgnoreCase(keyword);
                        break;
                    case "area":
                        results = storageRepo.findByAreaContainingIgnoreCase(keyword);
                        break;
                    default:
                        results = storageRepo.findByNameContainingIgnoreCase(keyword);
                }
                if (results.isEmpty()) {
                    model.addAttribute("error", "No records found for: " + keyword);
                }
            } else {
                results = storageRepo.findAll();
            }
            
            model.addAttribute("records", results);
            model.addAttribute("searchPerformed", true);
            
        } catch (Exception e) {
            model.addAttribute("error", "Search failed: " + e.getMessage());
            model.addAttribute("records", storageRepo.findAll());
        }
        
        return "admin_dashboard";
    }
}