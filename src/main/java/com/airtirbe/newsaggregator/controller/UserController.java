package com.airtirbe.newsaggregator.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.airtirbe.newsaggregator.dto.UserDto;
import com.airtirbe.newsaggregator.entity.User;
import com.airtirbe.newsaggregator.service.UserService;

@RestController
public class UserController {

    @Autowired
    private UserService _userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody UserDto userDto) {
        User registeredUser =  _userService.registerUser(userDto);
        String verificationToken = UUID.randomUUID().toString();
        String verificationUrl = "http://localhost:9900/verifyRegistrationToken?token=" + verificationToken;
        _userService.saveVerificationToken(registeredUser, verificationToken);
        return "User registered successfully. Please verify your email by clicking on the following link: " + verificationUrl;
    }

    @PostMapping("/verifyRegistrationToken")
    public String verifyRegistrationToken(@RequestParam String token) {
        boolean isVerificationValid = _userService.verifyRegistrationToken(token);
        if(isVerificationValid){
            _userService.enableUser(token);
            return "User account has been successfully verified and enabled.";
        }
        return "Invalid or expired verification token.";
    }
    
    @PostMapping("/signin")
    public String loginUser(@RequestParam String email, @RequestParam String password) {
        return _userService.loginUser(email, password);
    }

    
}
