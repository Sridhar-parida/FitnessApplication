package com.example.demo.Controller;

import com.example.demo.Entity.UserEntity;
import com.example.demo.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class AuthController {


private final UserRepository userRepository;


public AuthController(UserRepository userRepository) {
this.userRepository = userRepository;
}


@GetMapping("/register")
public String registerPage(Model model) {
model.addAttribute("user", new UserEntity());
return "register";
}


@PostMapping("/register")
public String doRegister( UserEntity user, BindingResult result, Model model) {
if (userRepository.existsByUsername(user.getUsername())) {
result.rejectValue("username", "exists", "Username already exists");
}
if (result.hasErrors()) {
model.addAttribute("user", user);
return "register";
}
userRepository.save(user);
model.addAttribute("msg", "Registration successful! Please login.");
return "redirect:/login";
}

@GetMapping("/login")
public String loginPage(Model model) {
model.addAttribute("user", new UserEntity());
return "login";
}


@PostMapping("/login")
public String doLogin(UserEntity form, HttpSession session, Model model) {
return userRepository.findByUsername(form.getUsername())
.filter(u -> u.getPassword().equals(form.getPassword())) 
.map(u -> {
session.setAttribute("user", u.getUsername());
return "redirect:/home";
})
.orElseGet(() -> {
model.addAttribute("user", form);
model.addAttribute("error", "Invalid credentials");
return "login";
});
}


@GetMapping("/logout")
public String logout(HttpSession session) {
if (session != null) session.invalidate();
return "redirect:/login";
}
}