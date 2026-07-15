package com.keykick.fit_analyzer.common.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final ErrorCode errorCode;
    // 이게 예외 던지는 쪽에서 메시지를 정의해줘야 하는 경우 vs 그냥 예외처리하는 쪽(전역 예외 클래스)에서 정해도 되는지를 구분지어야 할텐데...
    // validation은 전역 예외 클래스에서 처리해도 되는데 그 외 에러는 모르겠네... 일단 지금은 필요 없음 나중에 필요하면 넣기.
    // 근데 service에서 메시지를 정의하는 게 맞지 않나 싶음... 에러가 난쪽에서 메시지를 정해야지 여러 예외 잡는 쪽에서 임의로 정하는 건 뭔가 부정확한 느낌..

    public BusinessException(ErrorCode errorcode, String message) {
        super(message);
        this.errorCode = errorcode;
    }
}