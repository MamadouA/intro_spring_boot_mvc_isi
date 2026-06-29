package com.esmt.intro_spring_mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String home(Model model) {
        String message = "Bienvenue dans mon application Spring MVC!.";

        model.addAttribute("message", message);

        return "home";
    }
}
