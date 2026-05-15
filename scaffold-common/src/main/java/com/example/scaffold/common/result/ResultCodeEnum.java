package com.example.scaffold.common.result;

import lombok.Getter;

@Getter
public enum ResultCodeEnum implements ErrorCode {

    SUCCESS("000000", "success", 200),
    PARAM_ERROR("A0400", "request parameter error", 400),
    BIZ_ERROR("B0001", "business error", 400),
    SYSTEM_ERROR("B0500", "system error", 500),
    METHOD_NOT_ALLOWED("A0405", "request method not allowed", 405);

    private final String code;
    private final String message;
    private final int httpStatus;

    ResultCodeEnum(String code, String message, int httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}
