package com.mugilan.expense_manager.controller;

import com.mugilan.expense_manager.model.User;
import com.mugilan.expense_manager.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final UserService userService;

    public ResponseEntity<?> register (@RequestBody User user) {
        return ResponseEntity.ok(userService.register(user));
    }
}
