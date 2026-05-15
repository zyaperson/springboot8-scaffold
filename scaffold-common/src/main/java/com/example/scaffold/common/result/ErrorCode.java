package com.example.scaffold.common.result;

public interface ErrorCode {

    String getCode();

    String getMessage();

    int getHttpStatus();
}
