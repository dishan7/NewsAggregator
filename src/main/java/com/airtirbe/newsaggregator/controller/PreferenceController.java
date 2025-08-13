package com.airtirbe.newsaggregator.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.airtirbe.newsaggregator.entity.Preference;
import com.airtirbe.newsaggregator.service.UserService;

@RestController
public class PreferenceController {

    @Autowired
    private UserService _userService;

    @GetMapping("/preferences")
    @PreAuthorize("hasRole('USER')")
    public List<Preference> getUserPreferences() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        System.out.println("Fetching preferences for user: " + email);
        authentication.getAuthorities().forEach(authority -> {
            System.out.println("Authority: " + authority.getAuthority());
        });
        if(authentication.getAuthorities().isEmpty()){
            System.out.println("No authorities found for the user.");
            return new ArrayList<Preference>();
        }
        List<Preference> preferences = _userService.getUserPreferences(email);
        return preferences;
    }

    @PostMapping("/preferences")
    @PreAuthorize("hasRole('USER')")
    public String updateUserPreferences(@RequestBody List<Preference> preferences) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        authentication.getAuthorities().forEach(authority -> {
            System.out.println("Authority: " + authority.getAuthority());
        });
        if(authentication.getAuthorities().isEmpty()){
            System.out.println("No authorities found for the user.");
            return "No authorities found for the user.";
        }
        return _userService.updateUserPreferences(email, preferences);
    }
    
}
