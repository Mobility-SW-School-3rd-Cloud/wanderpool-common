package com.wanderpool.be.global.handler;

import static org.assertj.core.api.Assertions.assertThat;

import com.wanderpool.be.global.code.CommonErrorCode;
import com.wanderpool.be.global.exception.InvalidException;
import com.wanderpool.be.global.response.ApiResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handlesBusinessExceptionAsApiResponse() {
        InvalidException exception = new InvalidException("회원 식별자가 올바르지 않습니다.");

        ResponseEntity<ApiResponse<?>> response = handler.handleBusinessException(exception);

        ApiResponse<?> body = response.getBody();
        CommonErrorCode errorCode = CommonErrorCode.INVALID_INPUT;

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(body).isNotNull();
        assertThat(body.success()).isFalse();
        assertThat(body.code()).isEqualTo(errorCode.getCode());
        assertThat(body.message()).isEqualTo(errorCode.getMessage());
    }

    @Test
    void handlesUnexpectedExceptionAsInternalServerError() {
        RuntimeException exception = new RuntimeException("내부 구현 오류");

        ResponseEntity<ApiResponse<?>> response = handler.handleException(exception);

        ApiResponse<?> body = response.getBody();
        CommonErrorCode errorCode = CommonErrorCode.INTERNAL_SERVER_ERROR;

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(body).isNotNull();
        assertThat(body.success()).isFalse();
        assertThat(body.code()).isEqualTo(errorCode.getCode());
        assertThat(body.message()).isEqualTo(errorCode.getMessage());
    }
}
