package com.chatconnect.ChatConnect.controller;

import com.chatconnect.ChatConnect.service.ChatService;
import com.chatconnect.ChatConnect.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        String username = (String) session.getAttribute("username");

        model.addAttribute("username", username);

        // Old chat history
        model.addAttribute("messages", chatService.getAllMessages());

        // All registered users
        model.addAttribute("users", userService.getAllUsers());

        return "chat";
    }
}