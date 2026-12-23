package com.vibe.ai.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.vibe.ai.model.User;
import com.vibe.ai.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

   
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public Optional<User> update(Long id, User user) {
        return userRepository.update(id, user);
    }

    public boolean deleteById(Long id) {
        return userRepository.deleteById(id);
    }
}
