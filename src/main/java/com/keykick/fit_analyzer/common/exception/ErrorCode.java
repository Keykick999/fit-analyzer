package com.keykick.fit_analyzer.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    VALIDATION_ERROR(
            HttpStatus.BAD_REQUEST,
            "METHOD_ARGUMENT_NOT_VALID"
    ),  // 근데 이게 어느 인자가 어떻게 잘못되었는지도 알려줘야 할 수도 있지 않나?(아 그래서 메시지 쓰는구나)
    BODY_PROFILE_NOT_FOUND(
            HttpStatus.NOT_FOUND,
            "BODY_PROFILE_NOT_FOUND"
    );

    private final HttpStatus status;
    private final String code;

    ErrorCode(HttpStatus status, String code) {
        this.status = status;
        this.code = code;
    }
}