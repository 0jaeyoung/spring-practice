package com.jaeng.practice.dto;

import com.jaeng.practice.entity.User;
import lombok.Getter;

public class UserDto {
    @Getter
    public static class SaveRequest {
        private String name;
    }

    @Getter
    public static class Response {
        private Long id;
        private String name;

        public Response(User user) {
            this.id = user.getId();
            this.name = user.getName();
        }
    }
}
