package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.domain;

import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Table(name = "messages")
public record Message(

        Long id,
        @Column("message")
        String message,
        @Column("created_at")
        LocalDateTime createdAt,
        @Column("pinned")
        boolean pinned
) {
}
