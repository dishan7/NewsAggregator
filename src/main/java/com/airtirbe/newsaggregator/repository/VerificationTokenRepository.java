package com.airtirbe.newsaggregator.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.airtirbe.newsaggregator.entity.VerificationToken;

@Repository
public interface VerificationTokenRepository extends CrudRepository<VerificationToken, Long> {

    public VerificationToken findByToken(String token);
    
}
