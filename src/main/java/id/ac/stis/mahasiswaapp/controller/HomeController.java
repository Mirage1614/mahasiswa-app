package id.ac.stis.mahasiswaapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class HomeController {
    @GetMapping("hello")
    public String hello(Model model) {
        model.addAttribute("message", "Spring Boot Berjalan!");
        return "hello";
    }
}
