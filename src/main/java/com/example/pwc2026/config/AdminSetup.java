package com.example.pwc2026.config;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Component
public class AdminSetup {

    private final FirebaseApp firebaseApp;

    public AdminSetup(FirebaseApp firebaseApp){
        this.firebaseApp = firebaseApp;
    }

    @PostConstruct
    public void setupAdmin() throws Exception{
        String userId = "MItHTMKTDzfc6MRYD3zKJTOpt4G2";
        Map<String, Object> claims = new HashMap<>();
        claims.put("admin", true);
        FirebaseAuth.getInstance(firebaseApp).setCustomUserClaims(userId, claims);
        System.out.println("User " + userId + " is now admin");
    }
}
