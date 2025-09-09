package com.codeOn.expenseTracker.controller;

import com.codeOn.expenseTracker.services.EmailService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
@AllArgsConstructor
public class HomeController {
    private final EmailService emailService;

    @GetMapping("/status")
    public String healthCheck(){
        return "Appliation is Running";
    }
    @GetMapping("/sendMail")
    public String sendMail() throws Exception {
        emailService.sendEmail("anurag0429rai@gmail.com","this is subject","hello there");
        return "mail send successfully";
    }
    @GetMapping("/authenticationTest")
    public String authenticationTest(){
        return "authentication passed";
    }
}
