package com.example.demo.services;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public void updateById(Integer id,User user)
    {
        userRepository.findById(id)
            .map(existingUser -> {
                existingUser.setName(user.getName());
                return userRepository.save(user); 
            })
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }
}
