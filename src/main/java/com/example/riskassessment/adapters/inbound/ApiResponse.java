package com.example.riskassessment.adapters.inbound;

import com.example.riskassessment.domain.EnumHttpStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class ApiResponse<T> {

    private String status;
    private int code;
    private String message;
    private T data;

    public ApiResponse(String status, int code, String message, T data) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.data = data;
    }
}
