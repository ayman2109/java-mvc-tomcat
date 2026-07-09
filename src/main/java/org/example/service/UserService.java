package org.example.service;

import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.example.entity.User;

import java.util.List;

@Service
public class UserService {
    private UserRepository repository;

    public UserService(UserRepository rep) {
        repository = rep;
    }

    public User createUser(User user) {
        return  repository.save(user);
    }

    public User getStudent(Long id) {
        return repository.getUser(id);
    }

    public List<User> getAllStudents() {
        return repository.getAll();
    }
}
