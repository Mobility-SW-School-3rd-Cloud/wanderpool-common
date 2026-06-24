package com.wanderpool.be.global.code;

import org.springframework.http.HttpStatus;

public interface SuccessCode {

    HttpStatus getStatus();

    String getCode();

    String getMessage();
}
