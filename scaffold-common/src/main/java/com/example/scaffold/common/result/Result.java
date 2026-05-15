package com.example.scaffold.common.result;

import java.time.LocalDateTime;

import com.example.scaffold.common.util.TraceIdUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {

    private String code;

    private String message;

    private T data;

    private String traceId;

    private LocalDateTime timestamp;

    public static <T> Result<T> success(T data) {
        return of(ResultCodeEnum.SUCCESS, data, null);
    }

    public static <T> Result<T> failure(ErrorCode errorCode) {
        return of(errorCode, null, null);
    }

    public static <T> Result<T> failure(String code, String message) {
        return Result.<T>builder()
                .code(code)
                .message(message)
                .traceId(TraceIdUtil.getTraceId())
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> Result<T> failure(ErrorCode errorCode, String message) {
        return Result.<T>builder()
                .code(errorCode.getCode())
                .message(message)
                .traceId(TraceIdUtil.getTraceId())
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> Result<T> failure(ErrorCode errorCode, String message, String traceId) {
        return of(errorCode, null, message, traceId);
    }

    private static <T> Result<T> of(ErrorCode errorCode, T data, String traceId) {
        return of(errorCode, data, errorCode.getMessage(), traceId);
    }

    private static <T> Result<T> of(ErrorCode errorCode, T data, String message, String traceId) {
        return Result.<T>builder()
                .code(errorCode.getCode())
                .message(message)
                .data(data)
                .traceId(traceId == null ? TraceIdUtil.getTraceId() : traceId)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
