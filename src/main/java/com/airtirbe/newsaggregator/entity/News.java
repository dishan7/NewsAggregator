package com.airtirbe.newsaggregator.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long newsId;

    private String newsString;
    
    @ManyToOne
    private Preference newsPreference;

    public News() {
    }

    public News(Long newsId, String newsString, Preference newsPreference) {
        this.newsId = newsId;
        this.newsString = newsString;
        this.newsPreference = newsPreference;
    }

    public Long getNewsId() {
        return newsId;
    }

    public void setNewsId(Long newsId) {
        this.newsId = newsId;
    }

    public String getNewsString() {
        return newsString;
    }

    public void setNewsString(String newsString) {
        this.newsString = newsString;
    }

    public Preference getNewsPreference() {
        return newsPreference;
    }

    public void setNewsPreference(Preference newsPreference) {
        this.newsPreference = newsPreference;
    }
}
