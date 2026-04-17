package com.mugilan.expense_manager.service;

import com.mugilan.expense_manager.model.User;
import com.mugilan.expense_manager.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register (User user) {
        return userRepository.save(user);
    }

}
