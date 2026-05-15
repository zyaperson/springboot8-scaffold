package com.example.scaffold.common.util;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.example.scaffold.common.constant.TraceConstant;
import org.slf4j.MDC;

public final class TraceIdUtil {

    private TraceIdUtil() {
    }

    public static String getOrCreateTraceId(String traceId) {
        return StrUtil.isBlank(traceId) ? IdUtil.fastSimpleUUID() : traceId;
    }

    public static void setTraceId(String traceId) {
        MDC.put(TraceConstant.TRACE_ID, traceId);
    }

    public static String getTraceId() {
        return MDC.get(TraceConstant.TRACE_ID);
    }

    public static void clear() {
        MDC.remove(TraceConstant.TRACE_ID);
    }
}
