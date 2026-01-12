package com.example.demo.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {


@GetMapping({"/", "/home"})
public String home(HttpSession session) {
if (session == null || session.getAttribute("user") == null) {
return "redirect:/login";
}
return "home";
}
}