package com.jaeng.practice.controller;

import com.jaeng.practice.dto.UserDto;
import com.jaeng.practice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public void save(@RequestBody UserDto.SaveRequest request) {
        userService.save(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto.Response> get(@PathVariable Long id) {
        return ResponseEntity.ok(userService.get(id));
    }
}
