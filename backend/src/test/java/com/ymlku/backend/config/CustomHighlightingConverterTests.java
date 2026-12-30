package com.ymlku.backend.config;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.classic.joran.JoranConfigurator;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.LoggingEvent;
import ch.qos.logback.core.ConsoleAppender;
import ch.qos.logback.core.status.Status;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.core.io.ClassPathResource;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomHighlightingConverterTests {

    @ParameterizedTest
    @CsvSource({"ERROR, 1;31", "WARN, 1;33", "INFO, 0;32", "DEBUG, 0;36", "TRACE, 0;37"})
    void configuresLevelColorsAndTraceId(String levelName, String colorCode) throws Exception {
        LoggerContext context = new LoggerContext();
        try {
            JoranConfigurator configurator = new JoranConfigurator();
            configurator.setContext(context);
            configurator.doConfigure(new ClassPathResource("logback-spring.xml").getURL());

            ConsoleAppender<ILoggingEvent> appender =
                    (ConsoleAppender<ILoggingEvent>) context.getLogger(Logger.ROOT_LOGGER_NAME)
                            .getAppender("CONSOLE");
            PatternLayoutEncoder encoder = (PatternLayoutEncoder) appender.getEncoder();
            LoggingEvent event = new LoggingEvent();
            event.setLevel(Level.valueOf(levelName));
            event.setLoggerName("com.ymlku.backend.filter.LogFilter");
            event.setThreadName("test-thread");
            event.setMessage("日志高亮测试");
            event.setMDCPropertyMap(Map.of("traceId", "test-trace"));

            String formatted = encoder.getLayout().doLayout(event);

            assertTrue(formatted.contains("\033[" + colorCode + "m"));
            assertTrue(formatted.contains("\033[" + colorCode + "m日志高亮测试"));
            assertTrue(formatted.contains("[test-trace]"));
            assertFalse(formatted.contains("PARSER_ERROR"));
            assertFalse(context.getStatusManager().getCopyOfStatusList().stream()
                    .anyMatch(status -> status.getLevel() == Status.ERROR));
        } finally {
            context.stop();
        }
    }
}
