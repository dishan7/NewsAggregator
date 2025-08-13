package com.airtirbe.newsaggregator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.airtirbe.newsaggregator.entity.News;
import com.airtirbe.newsaggregator.service.UserService;

@RestController
public class NewsController {

    @Autowired
    private UserService _userService;

    @PostMapping("/news")
    public News addNews(@RequestBody News news) {
        return _userService.addNews(news);
    }
    
}
