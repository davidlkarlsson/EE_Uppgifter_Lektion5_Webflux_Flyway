package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.exception;

import java.util.List;

public record ApiErrorResponse(
        int status,
        String error,
        List<ValidationError> errors
) {}
