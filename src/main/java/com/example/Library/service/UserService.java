package com.example.Library.service;

import com.example.Library.model.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    User getUserByUsername(String username);
    List<User> getAllUsers();
    User findByUsername(String username);
    List<User> getAllStudents();

}
