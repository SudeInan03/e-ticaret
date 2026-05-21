package com.example.ecomerce.service;

import com.example.ecomerce.dto.UserRegisterDto;
import com.example.ecomerce.model.user;
import com.example.ecomerce.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String registerUser(UserRegisterDto dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            return "Hata: Bu kullanıcı adı zaten alınmış!";
        }

        user userEntity = new user();
        userEntity.setUsername(dto.getUsername());
        userEntity.setPassword(dto.getPassword());
        userEntity.setEmail(dto.getEmail());

        userRepository.save(userEntity);
        return "Kullanıcı başarıyla kaydedildi!";
    }

    public String loginUser(String username, String password) {
        Optional<user> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return "Giriş Başarılı! Hoş geldiniz, " + username;
        }
        return "Hata: Kullanıcı adı veya şifre yanlış!";
    }
}