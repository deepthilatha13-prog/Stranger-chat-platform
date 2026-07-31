package com.chatconnect.ChatConnect.service;

import com.chatconnect.ChatConnect.model.User;
import com.chatconnect.ChatConnect.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public User login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    // Get all registered users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}