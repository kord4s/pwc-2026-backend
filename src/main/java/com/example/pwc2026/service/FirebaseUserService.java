package com.example.pwc2026.service;

import com.example.pwc2026.repository.FirebaseUserRepository;
import com.example.pwc2026.security.FirebaseUser;
import com.google.firebase.auth.ExportedUserRecord;
import com.google.firebase.auth.UserRecord;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FirebaseUserService {
    private final FirebaseUserRepository firebaseUserRepository;

    public FirebaseUserService(FirebaseUserRepository firebaseUserRepository){
        this.firebaseUserRepository = firebaseUserRepository;
    }

    public List<FirebaseUser> getAllUsers() throws Exception{
        List<FirebaseUser> result = new ArrayList<>();
        for (ExportedUserRecord record : firebaseUserRepository.findAll()){
            boolean isAdmin = Boolean.TRUE.equals(record.getCustomClaims().get("admin"));
            result.add(new FirebaseUser(record.getUid(), record.getEmail(), isAdmin));
        }
        return result;
    }

    public FirebaseUser getUserById(String id) throws Exception{
        UserRecord record = firebaseUserRepository.findById(id);
        if(record != null) {
            boolean isAdmin = Boolean.TRUE.equals(record.getCustomClaims().get("admin"));
            return new FirebaseUser(record.getUid(), record.getEmail(), isAdmin);
        } else {
            return null;
        }
    }
}
