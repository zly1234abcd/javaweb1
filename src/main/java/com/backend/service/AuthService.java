package com.backend.service;

import com.backend.entity.User;
import com.backend.repository.UserRepository;
import com.backend.util.TokenManager;
import com.backend.dto.LoginRequest;
import com.backend.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenManager tokenManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest loginRequest) {
        Optional<User> user = userRepository.findByUsername(loginRequest.getUsername());
        if (user.isEmpty()) {
            throw new RuntimeException("用户不存在");
        }

        User foundUser = user.get();
        if (!foundUser.getIsActive()) {
            throw new RuntimeException("用户已被禁用");
        }

        if (!passwordEncoder.matches(loginRequest.getPassword(), foundUser.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        String token = tokenManager.generateToken(foundUser.getUsername());
        return new LoginResponse(token, foundUser.getUsername(), foundUser.getUserType());
    }

    public User register(String username, String password, String email, String realName) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("用户名已存在");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setRealName(realName);
        user.setUserType("user");
        user.setIsActive(true);

        return userRepository.save(user);
    }

    public User validateToken(String token) {
        String username = tokenManager.validateToken(token);
        if (username == null) {
            throw new RuntimeException("令牌无效");
        }
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
}
