package com.example.marvelfan.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class FanController {

    @GetMapping("/fan")
    public String fan(Model model, HttpSession session){
        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }
        model.addAttribute("heading", "Welcome, Merc and Mutant Fans!");
        List<String> deadpoolFacts = List.of("Deadpool’s real name is Wade Wilson.", "He is a Marvel antihero known for his humour and sarcasm.", "He possesses an extraordinary healing factor.", "He frequently breaks the fourth wall by talking to the audience.", "He is famous for his red and black costume.");
        List<String> wolverineFacts = List.of("Wolverine’s real name is James Howlett.", "He is a mutant and a member of the X-Men.", "He has retractable claws coated with adamantium", "He possesses enhanced senses and rapid healing abilities", "He is known for his aggressive personality and exceptional fighting skills.");
        model.addAttribute("deadpoolFacts", deadpoolFacts);
        model.addAttribute("wolverineFacts", wolverineFacts);
        return "fan";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }


}
