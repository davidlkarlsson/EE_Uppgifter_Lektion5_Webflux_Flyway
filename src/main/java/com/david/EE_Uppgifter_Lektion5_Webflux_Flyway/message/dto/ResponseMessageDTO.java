package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto;

import java.time.LocalDateTime;

public record ResponseMessageDTO(
        String message,
        LocalDateTime createdAt,
        boolean pinned
) {}
