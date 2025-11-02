package com.jaeng.practice.service;

import com.jaeng.practice.dto.UserDto;
import com.jaeng.practice.entity.User;
import com.jaeng.practice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public void save(UserDto.SaveRequest request) {
        User user = User.builder()
                .name(request.getName())
                .build();
        userRepository.save(user);
    }

    public UserDto.Response get(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("존재하지 않습니다."));
        return new UserDto.Response(user);
    }
}
