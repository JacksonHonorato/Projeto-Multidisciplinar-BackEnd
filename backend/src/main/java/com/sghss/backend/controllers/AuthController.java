package com.sghss.backend.controllers;

import com.sghss.backend.models.User;
import com.sghss.backend.security.JwtUtil;
import com.sghss.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User u) {
        return userService.register(u);
    }

    @PostMapping("/login")
    public String login(@RequestBody User u) {
        User user = userService.findByEmail(u.getEmail());

        if (user == null) {
            return "Usuário não encontrado";
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
