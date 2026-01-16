package com.example.pwc2026.controller.test;


import com.example.pwc2026.security.FirebaseUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/secure")
public class SecurityTestController {
    @GetMapping("/me")
    public FirebaseUser me(@AuthenticationPrincipal FirebaseUser user){
        return user;
    }
}
