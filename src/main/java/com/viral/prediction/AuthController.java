package com.viral.prediction;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userRepository.save(user);
        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> data) {

        User user = userRepository.findByEmail(data.get("email"));

        if (user != null && user.getPassword().equals(data.get("password"))) {
            return "Login Successful";
        }

        return "Invalid Credentials";
    }
}
