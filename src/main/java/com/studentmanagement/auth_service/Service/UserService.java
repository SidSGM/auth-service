package com.studentmanagement.auth_service.Service;

import com.studentmanagement.auth_service.Model.User;
import com.studentmanagement.auth_service.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User saveUser(User user) {
        userRepository.save(user);
        return user;
    }
}
