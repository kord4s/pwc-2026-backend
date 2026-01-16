package com.example.pwc2026.controller;

import com.example.pwc2026.exception.ResourceNotFoundException;
import com.example.pwc2026.security.FirebaseUser;
import com.example.pwc2026.service.FirebaseUserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class FirebaseUserController {

    private final FirebaseUserService firebaseUserService;

    public FirebaseUserController(FirebaseUserService firebaseUserService){
        this.firebaseUserService = firebaseUserService;
    }

    @GetMapping("/me")
    public FirebaseUser getCurrentUser(Authentication authentication){
        return (FirebaseUser) authentication.getDetails();
    }

    @GetMapping("/{userId}")
    @PreAuthorize("hasAuthority('admin')")
    public FirebaseUser getUserById(@PathVariable String userId) throws Exception {
        FirebaseUser user = firebaseUserService.getUserById(userId);
        if(user == null){
            throw new ResourceNotFoundException("User with id " + userId + " not found");
        }
        return user;
    }

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('admin')")
    public List<FirebaseUser> getAllUsers() throws Exception{
        return firebaseUserService.getAllUsers();
    }
}
