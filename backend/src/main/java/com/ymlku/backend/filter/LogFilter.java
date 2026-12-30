package com.ymlku.backend.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class LogFilter extends OncePerRequestFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(LogFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        Map<String, String> previousContext = MDC.getCopyOfContextMap();
        String traceId = UUID.randomUUID().toString().replace("-", "");
        String ip = getClientIp(request);
        long startTime = System.nanoTime();
        boolean completed = false;
        try {
            MDC.put("traceId", traceId);
            MDC.put("ip", ip);
            response.setHeader("X-Trace-Id", traceId);
            filterChain.doFilter(request, response);
            completed = true;
        } finally {
            try {
                int status = response.getStatus();
                if (!completed && status < HttpServletResponse.SC_INTERNAL_SERVER_ERROR) {
                    status = HttpServletResponse.SC_INTERNAL_SERVER_ERROR;
                }
                long durationMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);
                LOGGER.info("IP={} uri={} method={} status={} cost={}ms traceId={}",
                        ip, request.getRequestURI(), request.getMethod(), status, durationMillis, traceId);
            } finally {
                if (previousContext == null) {
                    MDC.clear();
                } else {
                    MDC.setContextMap(previousContext);
                }
            }
        }
    }

    private String getClientIp(HttpServletRequest request) {
        for (String headerName : List.of("X-Forwarded-For", "X-Real-IP", "CF-Connecting-IP")) {
            String headerValue = request.getHeader(headerName);
            if (headerValue != null) {
                String ip = headerValue.split(",", 2)[0].trim();
                if (!ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
                    return ip;
                }
            }
        }
        return request.getRemoteAddr();
    }
}
