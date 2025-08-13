package com.airtirbe.newsaggregator.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.airtirbe.newsaggregator.entity.User;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    public User findByEmail(String email);
    
}
