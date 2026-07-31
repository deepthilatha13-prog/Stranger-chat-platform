package com.chatconnect.ChatConnect.controller;

import com.chatconnect.ChatConnect.model.ChatEntity;
import com.chatconnect.ChatConnect.model.ChatMessage;
import com.chatconnect.ChatConnect.service.ChatService;
import com.chatconnect.ChatConnect.service.OnlineUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {

    @Autowired
    private OnlineUserService onlineUserService;

    @Autowired
    private ChatService chatService;

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message) {

        if (message.getType() == ChatMessage.MessageType.JOIN) {
            onlineUserService.addUser(message.getSender());
        }

        if (message.getType() == ChatMessage.MessageType.LEAVE) {
            onlineUserService.removeUser(message.getSender());
        }

        if (message.getType() == null) {
            message.setType(ChatMessage.MessageType.CHAT);
        }

        // Save only normal chat messages
        if (message.getType() == ChatMessage.MessageType.CHAT) {

            ChatEntity chatEntity = new ChatEntity(
                    message.getSender(),
                    message.getReceiver(),
                    message.getContent(),
                    message.getTime()
            );

            chatService.saveMessage(chatEntity);
        }

        return message;
    }
}