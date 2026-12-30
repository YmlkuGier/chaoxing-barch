package com.ymlku.backend.config;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.pattern.CompositeConverter;

public class CustomHighlightingConverter extends CompositeConverter<ILoggingEvent> {

    @Override
    protected String transform(ILoggingEvent event, String input) {
        return switch (event.getLevel().toInt()) {
            case Level.ERROR_INT -> "\033[1;31m" + input + "\033[0m";
            case Level.WARN_INT -> "\033[1;33m" + input + "\033[0m";
            case Level.INFO_INT -> "\033[0;32m" + input + "\033[0m";
            case Level.DEBUG_INT -> "\033[0;36m" + input + "\033[0m";
            case Level.TRACE_INT -> "\033[0;37m" + input + "\033[0m";
            default -> input;
        };
    }
}
