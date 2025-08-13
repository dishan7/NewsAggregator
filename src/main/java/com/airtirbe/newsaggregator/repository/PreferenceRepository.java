package com.airtirbe.newsaggregator.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.airtirbe.newsaggregator.entity.Preference;

@Repository
public interface PreferenceRepository extends CrudRepository<Preference, Long> {
    
}
