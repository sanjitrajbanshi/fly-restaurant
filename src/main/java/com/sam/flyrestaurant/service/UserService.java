package com.sam.flyrestaurant.service;

import com.sam.flyrestaurant.Entity.User;
import org.springframework.stereotype.Service;
import com.sam.flyrestaurant.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User getFirstUser() {

        return repository.findAll().get(0);

    }

}
