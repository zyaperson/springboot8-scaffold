package com.example.scaffold.common.exception;

import com.example.scaffold.common.result.ErrorCode;
import com.example.scaffold.common.result.ResultCodeEnum;
import lombok.Getter;

@Getter
public class BizException extends RuntimeException {

    private final String code;

    private final int httpStatus;

    public BizException(String message) {
        this(ResultCodeEnum.BIZ_ERROR, message);
    }

    public BizException(ErrorCode errorCode) {
        this(errorCode, errorCode.getMessage());
    }

    public BizException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
        this.httpStatus = errorCode.getHttpStatus();
    }
}
