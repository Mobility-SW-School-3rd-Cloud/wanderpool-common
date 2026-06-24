package com.wanderpool.be.global.exception;

import com.wanderpool.be.global.code.CommonErrorCode;

public class InvalidException extends BusinessException {

    public InvalidException() {
        super(CommonErrorCode.INVALID_INPUT);
    }

    public InvalidException(String message) {
        super(CommonErrorCode.INVALID_INPUT, message);
    }
}
