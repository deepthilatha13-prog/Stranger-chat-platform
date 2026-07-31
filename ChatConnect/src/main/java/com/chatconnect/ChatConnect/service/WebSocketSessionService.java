package com.chatconnect.ChatConnect.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class WebSocketSessionService {

    private final ConcurrentHashMap<String, String> userSessions = new ConcurrentHashMap<>();

    public void addSession(String username, String sessionId) {
        userSessions.put(username, sessionId);
    }

    public void removeSession(String username) {
        userSessions.remove(username);
    }

    public String getSession(String username) {
        return userSessions.get(username);
    }
}