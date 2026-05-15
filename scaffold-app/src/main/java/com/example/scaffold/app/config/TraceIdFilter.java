package com.example.scaffold.app.config;

import java.io.IOException;

import com.example.scaffold.common.constant.TraceConstant;
import com.example.scaffold.common.util.TraceIdUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TraceIdFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String traceId = TraceIdUtil.getOrCreateTraceId(request.getHeader(TraceConstant.TRACE_ID_HEADER));
        long startTime = System.currentTimeMillis();
        TraceIdUtil.setTraceId(traceId);
        response.setHeader(TraceConstant.TRACE_ID_HEADER, traceId);

        try {
            filterChain.doFilter(request, response);
        } finally {
            long costTime = System.currentTimeMillis() - startTime;
            log.info("Request completed, method={}, uri={}, status={}, cost={}ms, traceId={}",
                    request.getMethod(), request.getRequestURI(), response.getStatus(), costTime, traceId);
            TraceIdUtil.clear();
        }
    }
}
