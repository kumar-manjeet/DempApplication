package org.example.demoapplication.controller;

import org.example.demoapplication.entity.User;
import org.example.demoapplication.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        User user = userRepository.findById(id).orElseThrow();
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully!";
    }

    @PostMapping("/getName")
    public String getName(@RequestParam String name){
        return "Hello welcome to ci/cd pipeline tutorial!!"+name;
    }

    @GetMapping("/getStatus")
    public String getName(){
        return "Hello welcome to ci/cd pipeline tutorial!!";
    }
}

