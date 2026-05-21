package com.re.session7.service;

import com.re.session7.model.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthServiceImpl implements AuthService{

    List<User> users = new ArrayList<>();

    @Override
    public boolean login(String username, String password) {

        users.add(User.builder().username(username).password(password).build());
        return true;
    }
}
