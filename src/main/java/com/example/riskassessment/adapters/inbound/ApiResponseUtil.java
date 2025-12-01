package com.example.riskassessment.adapters.inbound;

import static com.example.riskassessment.domain.EnumHttpStatus.ERROR;
import static com.example.riskassessment.domain.EnumHttpStatus.SUCCESS;

public class ApiResponseUtil {
    private ApiResponseUtil() {}

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(
                SUCCESS.name(),
                200,
                message,
                data
        );
    }

    public static <T> ApiResponse<T> error(int code, String message, T data) {
        return new ApiResponse<>(
                ERROR.name(),
                code,
                message,
                data
        );
    }
}