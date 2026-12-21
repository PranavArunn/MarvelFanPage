package com.example.marvelfan.controller;

import com.example.marvelfan.entity.User;
import com.example.marvelfan.model.LoginForm;
import com.example.marvelfan.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class HomeController {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();


    public HomeController(UserRepository userRepository){
        this.userRepository = userRepository;
    }


    @GetMapping("/")
    public String gotohome(Model model){
        model.addAttribute("title", "Deadpool and Wolverine Fan Page");
        return "home";
    }

    @GetMapping("/login")
    public String login(Model model){
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String gotologin(@Valid @ModelAttribute("loginForm") LoginForm loginForm , BindingResult bindingResult, HttpSession session, Model model){

        if(bindingResult.hasErrors()){
            return "login";
        }
        Optional<User> found = userRepository.findByUsername(loginForm.getUsername());

        if(!found.isPresent() || !bCryptPasswordEncoder.matches(loginForm.getPassword(), found.get().getPassword())){
            model.addAttribute("loginError", "Invalid username or password");
            return "login";
        }

        session.setAttribute("username", found.get().getUsername());
        return "redirect:/fan";
    }


}
