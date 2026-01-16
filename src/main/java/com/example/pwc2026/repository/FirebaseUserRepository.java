package com.example.pwc2026.repository;

import com.google.firebase.auth.ExportedUserRecord;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.ListUsersPage;
import com.google.firebase.auth.UserRecord;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FirebaseUserRepository {

    public List<ExportedUserRecord> findAll() throws Exception {
        List<ExportedUserRecord> users = new ArrayList<>();
        ListUsersPage page = FirebaseAuth.getInstance().listUsers(null);

        while(page != null){
            page.getValues().forEach(users::add);
            page = page.getNextPage();
        }

        return users;
    }

    public UserRecord findById(String id) throws Exception{
        UserRecord userRecord = FirebaseAuth.getInstance().getUser(id);
        if(userRecord != null){
            return userRecord;
        }
        return null;
    }
}
