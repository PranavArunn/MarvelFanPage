package com.example.marvelfan.controller;

import com.example.marvelfan.entity.User;
import com.example.marvelfan.model.RegisterForm;
import com.example.marvelfan.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController{


    private final UserRepository userRepository;


    public RegisterController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    @GetMapping("/register")
    public String registerform(Model model){
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String gotoregister(@Valid @ModelAttribute("registerForm") RegisterForm form, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "register";
        }
        if(!form.getPassword().equals(form.getConfirmPassword())){
            bindingResult.rejectValue("confirmPassword", "mismatch", "Passwords do not match");
            return "register";
        }
        if(userRepository.findByUsername(form.getUsername()).isPresent()){
            bindingResult.rejectValue("username", "present", "Username already taken");
            return "register";
        }

        User user = new User();
        user.setUsername(form.getUsername());
        user.setPassword(encoder.encode(form.getPassword()));
        userRepository.save(user);
        return "redirect:/login";
    }

}
