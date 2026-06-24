package com.wanderpool.be.global.code;

import org.springframework.http.HttpStatus;

public enum CommonSuccessCode implements SuccessCode {

    // 조회 (S001~S099)
    SUCCESS_READ(HttpStatus.OK, "S001", "조회에 성공했습니다."),
    SUCCESS_READ_LIST(HttpStatus.OK, "S003", "목록 조회에 성공했습니다."),

    // 생성 (S100~S199)
    SUCCESS_CREATE(HttpStatus.CREATED, "S100", "생성에 성공했습니다."),

    // 수정 (S200~S299)
    SUCCESS_UPDATE(HttpStatus.OK, "S200", "수정에 성공했습니다."),

    // 삭제 (S300~S399)
    SUCCESS_DELETE(HttpStatus.OK, "S300", "삭제에 성공했습니다."),
    SUCCESS_DELETE_RESOURCE(HttpStatus.OK, "S302", "리소스 삭제에 성공했습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;

    CommonSuccessCode(HttpStatus status, String code, String message) {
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
