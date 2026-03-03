package com.example.weather;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String showLoginForm() {
        return "login";
    }

    @PostMapping
    public String loginUser(@RequestParam String username, @RequestParam String password, Model model, RedirectAttributes redirectAttributes) {
        System.out.println("Login attempt - Username: " + username + ", Password: " + password);
        
        // Validate credentials against registered users
        User user = userService.validateCredentials(username, password);
        
        if (user != null) {
            model.addAttribute("username", username);
            return "redirect:/dashboard";
        }
        
        model.addAttribute("error", "Username or password incorrect");
        return "login";
    }
}
