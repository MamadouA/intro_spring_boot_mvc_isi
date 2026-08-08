package com.esmt.intro_spring_mvc.subscription;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class SubscriptionController {
    private SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService service) {
        this.subscriptionService = service;
    }

    @RequestMapping("/")
    public String home(Model model) {
        String message = "Bienvenue dans mon application Spring MVC!.";
        model.addAttribute("message", message);
        return "home";
    }

    @PostMapping("register")
    public String register(@ModelAttribute Subscription subscription) {
        this.subscriptionService.create(subscription);
        return "redirect:/users";
    }

    @GetMapping("users")
    public String getUsers(Model model) {
        List<Subscription> subscriptions = this.subscriptionService.getAll();
        model.addAttribute("users", subscriptions);
        return "users";
    }
}
