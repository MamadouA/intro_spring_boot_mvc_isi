package com.esmt.intro_spring_mvc;

import com.esmt.intro_spring_mvc.dto.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class UserController {
    private UserService userService;

    public UserController(UserService service) {
        this.userService = service;
    }

    @RequestMapping("/")
    public String home(Model model) {
        String message = "Bienvenue dans mon application Spring MVC!.";

        model.addAttribute("message", message);

        return "home";
    }

    @PostMapping("register")
    public String register(@ModelAttribute User user) {
        this.userService.create(user);
        return "redirect:/users";
    }

    @GetMapping("users")
    public String getUsers(Model model) {
        List<User> users = this.userService.getAll();
        model.addAttribute("users", users);
        return "users";
    }
}
