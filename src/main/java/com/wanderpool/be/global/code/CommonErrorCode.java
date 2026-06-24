package com.wanderpool.be.global.code;

import org.springframework.http.HttpStatus;

public enum CommonErrorCode implements ErrorCode {

    // 입력값 검증 (E200~E299)
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "E200", "입력값이 올바르지 않습니다."),
    MISSING_PARAMETER(HttpStatus.BAD_REQUEST, "E201", "필수 파라미터가 누락되었습니다."),
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "E202", "입력값 검증에 실패했습니다."),

    // 리소스 (E300~E399)
    RESOURCE_NOT_FOUND(HttpStatus.NOT_FOUND, "E300", "요청한 리소스를 찾을 수 없습니다."),
    DUPLICATE_RESOURCE(HttpStatus.CONFLICT, "E301", "이미 존재하는 리소스입니다."),
    RESOURCE_ALREADY_DELETED(HttpStatus.GONE, "E302", "이미 삭제된 리소스입니다."),

    // 서버 오류 (E500~E599)
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "E500", "서버 내부 오류가 발생했습니다."),
    DATABASE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "E501", "데이터베이스 처리 중 오류가 발생했습니다."),
    EXTERNAL_API_ERROR(HttpStatus.BAD_GATEWAY, "E502", "외부 API 호출에 실패했습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;

    CommonErrorCode(HttpStatus status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }

    @Override
    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
