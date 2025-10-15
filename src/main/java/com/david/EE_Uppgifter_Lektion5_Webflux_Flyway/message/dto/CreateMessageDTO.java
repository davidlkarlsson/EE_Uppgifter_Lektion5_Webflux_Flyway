package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record CreateMessageDTO(

        @NotBlank(message = "Message cannot be blank nor contain only whitespaces")
        @Size(min = 10, max = 255, message = "Message must contain between 10-255 chars")
        String message,
        boolean pinned
) {}
