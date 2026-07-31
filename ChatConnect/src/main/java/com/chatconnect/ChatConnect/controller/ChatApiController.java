package com.chatconnect.ChatConnect.controller;

import com.chatconnect.ChatConnect.model.ChatEntity;
import com.chatconnect.ChatConnect.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ChatApiController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/conversation")
    public List<ChatEntity> getConversation(
            @RequestParam String user1,
            @RequestParam String user2) {

        return chatService.getConversation(user1, user2);
    }
}