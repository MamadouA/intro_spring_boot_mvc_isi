package com.esmt.intro_spring_mvc;

import com.esmt.intro_spring_mvc.dto.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository repository) {
        this.userRepository = repository;
    }

    // -
    public User create(User user) {
        // exceptions will be handle later
        return this.userRepository.save(user);
    }

    // -
    public List<User> getAll() {
        return this.userRepository.findAll();
    }
}
