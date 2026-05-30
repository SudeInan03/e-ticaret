package com.example.ecommerce.service;

import com.example.ecommerce.dto.UserRegisterDto;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // Constructor enjeksiyonu ile passwordEncoder bean'i alınıyor
    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Map<String, Object> registerUser(UserRegisterDto dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return Map.of("message", "Hata: Bu kullanıcı adı zaten alınmış!", "userId", null, "role", null);
        }

        User userEntity = new User();
        userEntity.setUsername(dto.getUsername());
        userEntity.setPassword(passwordEncoder.encode(dto.getPassword()));
        userEntity.setEmail(dto.getEmail());
        userEntity.setRole("USER");

        User saved = userRepository.save(userEntity);
        return Map.of("message", "Kullanıcı başarıyla kaydedildi!", "userId", saved.getId(), "role", saved.getRole());
    }

    public Map<String, Object> loginUser(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && passwordEncoder.matches(password, userOpt.get().getPassword())) {
            User user = userOpt.get();
            return Map.of("message", "Giriş Başarılı! Hoş geldiniz, " + username, "userId", user.getId(), "role", user.getRole());
        }
        return Map.of("message", "Hata: Kullanıcı adı veya şifre yanlış!", "userId", null, "role", null);
    }
}