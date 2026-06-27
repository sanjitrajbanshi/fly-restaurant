package com.sam.flyrestaurant.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



import com.sam.flyrestaurant.Entity.User;
import com.sam.flyrestaurant.service.UserService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:5173")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/user")
    public User getUser() {

        return service.getFirstUser();

    }

}
