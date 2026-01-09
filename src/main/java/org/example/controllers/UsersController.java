package org.example.controllers;

import org.example.entities.UserDetails;
import org.example.repositories.UserRepository;
import org.example.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/")
public class UsersController {
    @Autowired
    UserService userService;
    @Autowired
    UserRepository userRepository;

    @PostMapping("/user")
    public Optional<UserDetails> saveUser(){
        UserDetails user = new UserDetails("mitanshu", "kumar", "test@example.com", "123456");
        userService.save(user);
        userService.getUserById(1L);
        userRepository.findFirstnameById(1L);
        return userService.getUserById(1L);
    }

    @GetMapping("/users")
    public List<UserDetails> getUsers(){
        return userService.getUsers();
    }

    @GetMapping("/users/{id}")
    public Optional<UserDetails> getUser(@PathVariable long id){
        return userService.getUserById(id);
    }
}
