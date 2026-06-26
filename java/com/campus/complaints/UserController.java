package com.campus.complaints;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtility jwtUtility;
    
    // Register API
    @PostMapping("/register")
    public User register(@Valid @RequestBody User user) {
        return userService.registerUser(user);
    }
    // login API
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User loggedInUser = userService.login(user.getEmail(), user.getPassword());

        return jwtUtility.generateToken(
                loggedInUser.getEmail(),
                loggedInUser.getRole() // 🔥 role added
        );
    }
    
    //forgot pwd
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email,
                                @RequestParam String newPassword) {

        userService.resetPassword(email, newPassword);
        return "Password updated";
    }
}