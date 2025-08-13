package com.airtirbe.newsaggregator.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.airtirbe.newsaggregator.entity.News;
import com.airtirbe.newsaggregator.entity.Preference;

@Repository
public interface NewsRepository extends CrudRepository<News, Long> {

    public News findByNewsPreference(Preference preference);
    
}
