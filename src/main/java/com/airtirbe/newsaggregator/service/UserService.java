package com.airtirbe.newsaggregator.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.airtirbe.newsaggregator.dto.UserDto;
import com.airtirbe.newsaggregator.entity.News;
import com.airtirbe.newsaggregator.entity.Preference;
import com.airtirbe.newsaggregator.entity.User;
import com.airtirbe.newsaggregator.entity.VerificationToken;
import com.airtirbe.newsaggregator.repository.VerificationTokenRepository;
import com.airtirbe.newsaggregator.util.TokenUtil;
import com.airtirbe.newsaggregator.repository.NewsRepository;
import com.airtirbe.newsaggregator.repository.PreferenceRepository;
import com.airtirbe.newsaggregator.repository.UserRepository;


@Service
public class UserService {

    @Autowired
    private UserRepository _userRepository;

    @Autowired
    private PasswordEncoder _passwordEncoder;

    @Autowired
    private VerificationTokenRepository _verificationTokenRepository;

    @Autowired
    private PreferenceRepository _preferenceRepository;

    @Autowired
    private NewsRepository _newsRepository;

    public User registerUser(UserDto userDto){
        User registerUser = new User();
        registerUser.setEmail(userDto.getEmail());
        registerUser.setPassword(_passwordEncoder.encode(userDto.getPassword()));
        registerUser.setRole("ROLE_USER");
        List<Preference> preferences = new ArrayList<>();
        registerUser.setPreferences(preferences);
        registerUser.setEnabled(false);
        
        return _userRepository.save(registerUser);
    }

    public void saveVerificationToken(User user, String token) {
        VerificationToken verificationToken = new VerificationToken();
        verificationToken.setUser(user);
        verificationToken.setToken(token);
        verificationToken.setExpiryDate(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000)); // 24 hours expiry
        _verificationTokenRepository.save(verificationToken);
    }

    public boolean verifyRegistrationToken(String token) {
        VerificationToken storedToken = _verificationTokenRepository.findByToken(token);
        if(storedToken == null || storedToken.getExpiryDate().getTime() < System.currentTimeMillis()) {
            return false; // Token is invalid or expired
        }
        return true;
    }

    public void enableUser(String token){
        VerificationToken storedToken = _verificationTokenRepository.findByToken(token);
        User fetchedUser = storedToken.getUser();
        fetchedUser.setEnabled(true);
        _userRepository.save(fetchedUser);
        _verificationTokenRepository.delete(storedToken);
    }

    public String loginUser(String email, String password) {
        User user = _userRepository.findByEmail(email);
        if(user == null){
            return "User not found!";
        }

        if(!user.isEnabled()){
            return "User account is not enabled. Please verify your registration.";
        }

        boolean isMatch = _passwordEncoder.matches(password, user.getPassword());
        if(!isMatch){
            return "Invalid password!";
        }

        return TokenUtil.generateToken(user, user.getRole());
    }

    public List<Preference> getUserPreferences(String email) {
        User user = _userRepository.findByEmail(email);
        return user.getPreferences();
    }

    public String updateUserPreferences(String email, List<Preference> preferences) {
        User user = _userRepository.findByEmail(email);
        List<Preference> currentPreferences = user.getPreferences();
        currentPreferences.addAll(preferences);
        _userRepository.save(user);
        return "Preferences updated successfully.";
    }

    public News addNews(News news){
        Preference currentNewsPreference = news.getNewsPreference();
        Preference preference = _preferenceRepository.findById(currentNewsPreference.getPreferenceId()).get();
        preference.getNewsList().add(news);
        return _newsRepository.save(news);     
    }

    public List<News> getNewsByPreference(User user){
        List<Preference> preferences = user.getPreferences();
        List<News> newsList = new ArrayList<>();
        for(Preference preference : preferences){
            newsList.add(_newsRepository.findByNewsPreference(preference));
        }
        return newsList;
    }
}
