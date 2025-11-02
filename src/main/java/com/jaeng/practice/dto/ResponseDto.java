package com.jaeng.practice.dto;

import lombok.Builder;

@Builder
public class ResponseDto<T> {
    @Builder.Default
    private boolean result = true;
    private T error;
    private T data;
}
