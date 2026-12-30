package com.ymlku.backend.filter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.MDC;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(OutputCaptureExtension.class)
class LogFilterTests {

    private final LogFilter filter = new LogFilter();

    @AfterEach
    void clearLoggingContext() {
        MDC.clear();
    }

    @Test
    void logsRequestMetadataAndPreservesPayloads(CapturedOutput output) throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/configurations");
        request.setQueryString("password=query-secret");
        request.addHeader("Authorization", "Bearer header-secret");
        request.addHeader("X-Forwarded-For", "203.0.113.1, 192.0.2.1");
        request.addHeader("X-Real-IP", "203.0.113.2");
        request.setContent("password=body-secret".getBytes(StandardCharsets.UTF_8));
        MockHttpServletResponse response = new MockHttpServletResponse();
        MDC.put("traceId", "previous-trace");
        MDC.put("ip", "previous-ip");
        MDC.put("existing", "existing-value");

        filter.doFilter(request, response, (servletRequest, servletResponse) -> {
            assertTrue(MDC.get("traceId").matches("[0-9a-f]{32}"));
            assertEquals(MDC.get("traceId"), response.getHeader("X-Trace-Id"));
            assertEquals("203.0.113.1", MDC.get("ip"));
            assertEquals("password=body-secret",
                    new String(servletRequest.getInputStream().readAllBytes(), StandardCharsets.UTF_8));
            ((HttpServletResponse) servletResponse).setStatus(HttpServletResponse.SC_CREATED);
            servletResponse.getWriter().write("response-secret");
        });

        assertEquals(HttpServletResponse.SC_CREATED, response.getStatus());
        assertEquals("response-secret", response.getContentAsString());
        assertTrue(output.getOut().contains(
                "IP=203.0.113.1 uri=/api/configurations method=POST status=201 cost="));
        assertTrue(output.getOut().contains("traceId=" + response.getHeader("X-Trace-Id")));
        assertEquals("previous-trace", MDC.get("traceId"));
        assertEquals("previous-ip", MDC.get("ip"));
        assertEquals("existing-value", MDC.get("existing"));
        assertFalse(output.getAll().contains("query-secret"));
        assertFalse(output.getAll().contains("header-secret"));
        assertFalse(output.getAll().contains("body-secret"));
        assertFalse(output.getAll().contains("response-secret"));
    }

    @Test
    void logsFailureAndPropagatesException(CapturedOutput output) {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/base-templates/default");
        MockHttpServletResponse response = new MockHttpServletResponse();
        ServletException failure = new ServletException("exception-secret");

        ServletException thrown = assertThrows(ServletException.class,
                () -> filter.doFilter(request, response, (servletRequest, servletResponse) -> {
                    throw failure;
                }));

        assertSame(failure, thrown);
        assertEquals(HttpServletResponse.SC_OK, response.getStatus());
        assertTrue(output.getOut().contains("uri=/api/base-templates/default method=GET status=500 cost="));
        assertTrue(response.getHeader("X-Trace-Id").matches("[0-9a-f]{32}"));
        assertNull(MDC.get("traceId"));
        assertNull(MDC.get("ip"));
        assertFalse(output.getAll().contains("exception-secret"));
    }

    @ParameterizedTest
    @CsvSource({
            "X-Forwarded-For, ' 203.0.113.3, 192.0.2.1', 203.0.113.3",
            "X-Real-IP, 203.0.113.4, 203.0.113.4",
            "CF-Connecting-IP, 203.0.113.5, 203.0.113.5",
            "X-Forwarded-For, unknown, 192.0.2.10",
            "X-Real-IP, ' ', 192.0.2.10"
    })
    void resolvesClientIp(String headerName, String headerValue, String expectedIp) throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/containers");
        request.setRemoteAddr("192.0.2.10");
        request.addHeader(headerName, headerValue);
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, (servletRequest, servletResponse) ->
                assertEquals(expectedIp, MDC.get("ip")));
    }

    @ParameterizedTest
    @ValueSource(ints = {200, 400, 404, 500})
    void logsStatusAndClearsRequestContext(int status, CapturedOutput output) throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/containers");
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, (servletRequest, servletResponse) ->
                ((HttpServletResponse) servletResponse).setStatus(status));

        assertEquals(status, response.getStatus());
        assertTrue(output.getOut().contains("status=" + status + " cost="));
        assertNull(MDC.get("traceId"));
        assertNull(MDC.get("ip"));
    }
}
