package com.wanderpool.be.global.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.wanderpool.be.global.code.CommonSuccessCode;
import com.wanderpool.be.global.code.SuccessCode;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        String code,
        String message,
        T data,
        LocalDateTime timestamp
) {

    public static <T> ApiResponse<T> success(SuccessCode successCode, T data) {
        return new ApiResponse<>(
                true,
                successCode.getCode(),
                successCode.getMessage(),
                data,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> success(SuccessCode successCode) {
        return success(successCode, null);
    }

    public static <T> ApiResponse<T> successWithMessage(SuccessCode successCode, String customMessage, T data) {
        return new ApiResponse<>(
                true,
                successCode.getCode(),
                customMessage,
                data,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> successWithMessage(SuccessCode successCode, String customMessage) {
        return successWithMessage(successCode, customMessage, null);
    }

    public static <T> ApiResponse<T> ok() {
        return success(CommonSuccessCode.SUCCESS_READ);
    }

    public static <T> ApiResponse<T> created(T data) {
        return success(CommonSuccessCode.SUCCESS_CREATE, data);
    }

    public static <T> ApiResponse<T> created() {
        return success(CommonSuccessCode.SUCCESS_CREATE);
    }

    public static <T> ApiResponse<T> error(String code, String message) {
        return new ApiResponse<>(false, code, message, null, LocalDateTime.now());
    }
}
