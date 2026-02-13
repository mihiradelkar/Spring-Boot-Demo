package com.mihir.hello.service;
import com.mihir.hello.entity.User;
import com.mihir.hello.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// 3. SERVICE LAYER - Business Logic
@Service  // Marks this as a service component
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public User save(User user) {
        // Add business logic here (validation, etc.)
        return userRepository.save(user);
    }

    public User update(Long id, User user) {
        User existingUser = findById(id);
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        return userRepository.save(existingUser);
    }

    public void delete(Long id) {
        User user = findById(id);
        userRepository.delete(user);
    }

    public List<User> findByNameAndAge(String name, Integer age) {
        if (age != null) {
            return userRepository.findByNameAndAge(name, age);
        } else {
            return userRepository.findByName(name);
        }
    }
}
