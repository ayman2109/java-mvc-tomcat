package org.example.repository;

import org.example.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class UserRepository {

    private final HashMap<Long, User> users;

    public UserRepository() {
        users = new HashMap<>();
    }

    // Create
    public User save(User user) {
        users.put(user.getId(), user);
        return user;
    }

    // Read by ID
    public User getUser(Long id) {
        return users.get(id);
    }

    // Read all
    public List<User> getAll() {
        return new ArrayList<>(users.values());
    }

    // Update
    public User update(Long id, User updatedUser) {
        if (!users.containsKey(id)) {
            return null;
        }

        updatedUser.setId(id);
        users.put(id, updatedUser);
        return updatedUser;
    }

    // Delete
    public User delete(Long id) {
        return users.remove(id);
    }

    // Check existence
    public boolean exists(Long id) {
        return users.containsKey(id);
    }

    // Count
    public int count() {
        return users.size();
    }

    // Delete all
    public void deleteAll() {
        users.clear();
    }
}