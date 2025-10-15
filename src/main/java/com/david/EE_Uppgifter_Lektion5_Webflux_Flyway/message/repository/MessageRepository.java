package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.repository;

import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.domain.Message;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends R2dbcRepository<Message, Long> {
}
