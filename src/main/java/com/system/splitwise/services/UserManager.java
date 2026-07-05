package com.system.splitwise.services;

import com.system.splitwise.entities.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class UserManager {

    private Map<String, User> users;

    public UserManager() {
        users = new ConcurrentHashMap<>();
    }

    public void addUser(User user) {
        users.put(user.getUserId(), user);
        log.info("User added: {} - {}", user.getName(), user.getUserId());
    }

    public User getUser(String userId) {
        if(users.containsKey(userId)) {
            return users.get(userId);
        }
        throw new RuntimeException("User not found");
    }
}
