package org.example.controller;


import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User u = userService.createUser(user);
        return ResponseEntity.ok(u);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable("id") Long id) {
        User u  = userService.getStudent(id);
        return ResponseEntity.ok(u);
    }
    @GetMapping
    public ResponseEntity<List<User>> getAllUser() {
        List<User> u = userService.getAllStudents();
        return ResponseEntity.ok(u);
    }

}
