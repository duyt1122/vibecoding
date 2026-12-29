package com.vibe.ai.service;

import java.util.List;

import com.vibe.ai.exception.DuplicateResourceException;
import com.vibe.ai.exception.ResourceNotFoundException;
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

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Người dùng", "id", id));
    }

    public User save(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateResourceException("Người dùng", "email", user.getEmail());
        }
        return userRepository.save(user);
    }

    public User update(Long id, User user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Người dùng", "id", id));

        if (userRepository.existsByEmailAndIdNot(user.getEmail(), id)) {
            throw new DuplicateResourceException("Người dùng", "email", user.getEmail());
        }

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setAge(user.getAge());
        existingUser.setAddress(user.getAddress());
        existingUser.setGender(user.getGender());
        existingUser.setAvatar(user.getAvatar());
        existingUser.setCreatedAt(user.getCreatedAt());
        existingUser.setUpdatedAt(user.getUpdatedAt());
        return userRepository.save(existingUser);
    }

    public boolean deleteById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Người dùng", "id", id));
        userRepository.delete(user);
        return true;
    }
}
