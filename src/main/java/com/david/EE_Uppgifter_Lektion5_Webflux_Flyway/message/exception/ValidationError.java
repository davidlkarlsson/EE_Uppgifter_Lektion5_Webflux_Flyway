package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.exception;

public record ValidationError(
        String field,
        String message
) {}
