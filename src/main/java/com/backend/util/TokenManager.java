package com.backend.util;

import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenManager {
    private final Map<String, String> tokenStore = new ConcurrentHashMap<>();

    public String generateToken(String username) {
        String token = UUID.randomUUID().toString();
        tokenStore.put(token, username);
        return token;
    }

    public String validateToken(String token) {
        return tokenStore.get(token);
    }

    public void revokeToken(String token) {
        tokenStore.remove(token);
    }

    public boolean isValid(String token) {
        return tokenStore.containsKey(token);
    }
}
