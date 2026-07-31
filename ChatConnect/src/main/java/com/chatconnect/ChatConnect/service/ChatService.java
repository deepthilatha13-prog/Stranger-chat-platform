package com.chatconnect.ChatConnect.service;

import com.chatconnect.ChatConnect.model.ChatEntity;
import com.chatconnect.ChatConnect.repository.ChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    // Save message
    public ChatEntity saveMessage(ChatEntity chatEntity) {
        return chatRepository.save(chatEntity);
    }

    // Group chat history
    public List<ChatEntity> getAllMessages() {
        return chatRepository.findAll();
    }

    // Private conversation
    public List<ChatEntity> getConversation(String user1, String user2) {
        return chatRepository.findConversation(user1, user2);
    }

}