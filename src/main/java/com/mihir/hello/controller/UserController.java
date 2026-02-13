package com.mihir.hello.controller;

import com.mihir.hello.entity.User;
import com.mihir.hello.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 2. CONTROLLER LAYER - REST Endpoints
@RestController  // Combines @Controller + @ResponseBody (returns JSON)
@RequestMapping("/api/users")  // Base URL for all methods in this controller
public class UserController {
    @Autowired  // Dependency Injection
    private UserService userService;

    // GET all users: GET /api/users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    // GET single user: GET /api/users/123
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.findById(id);
    }

    // CREATE user: POST /api/users
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.save(user);
    }

    // UPDATE user: PUT /api/users/123
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.update(id, user);
    }
    // DELETE user: DELETE /api/users/123
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.delete(id);
    }
    // SEARCH with query params: GET /api/users/search?name=John&age=25
    @GetMapping("/search")
    public List<User> searchUsers(
            @RequestParam String name,
            @RequestParam(required = false) Integer age) {
        return userService.findByNameAndAge(name, age);
    }
}
