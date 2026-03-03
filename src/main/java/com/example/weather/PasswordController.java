package com.example.weather;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/forgot-password")
public class PasswordController {
    @Autowired
    private UserService userService;

    @GetMapping
    public String showForgotPasswordForm() {
        return "forgot-password";
    }

    @PostMapping
    public String processForgotPassword(@RequestParam String username,
                                        @RequestParam String newPassword,
                                        @RequestParam String confirmPassword,
                                        Model model) {
        // Validate that user exists
        User user = userService.findByUsername(username);
        if (user == null) {
            model.addAttribute("error", "Username not found");
            return "forgot-password";
        }

        // Validate passwords match
        if (newPassword == null || !newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match");
            return "forgot-password";
        }

        // Update user's password
        userService.updatePassword(username, newPassword);
        System.out.println("User " + username + " changed password to " + newPassword);
        model.addAttribute("username", username);
        return "forgot-password-success";
    }
}
